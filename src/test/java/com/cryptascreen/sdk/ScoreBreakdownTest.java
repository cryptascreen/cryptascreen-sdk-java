// Copyright (c) 2024-2026 CryptaCount, Inc.
// SPDX-License-Identifier: MIT
package com.cryptascreen.sdk;

import com.cryptascreen.sdk.WireServer.Resp;
import com.cryptascreen.sdk.model.*;
import com.cryptascreen.sdk.util.JsonUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Score explanation (scoreBreakdown, notAnalyzed, thresholds) and the read-only threshold calls")
class ScoreBreakdownTest {

    private static final String ADDR = "0x" + "ab".repeat(20);

    private static final String SAMPLE = """
            {"address":"%s","chain":"ethereum","coverage":"COVERED","riskScore":45,"riskLevel":"MEDIUM",
             "sanctionsMatch":false,"flags":[],"screenedAt":"2026-12-04T09:00:00Z","cacheHit":false,
             "breakdownVersion":"1","thresholdOutcome":"REVIEW","thresholdOutcomeReason":"SCORE_AT_OR_ABOVE_REVIEW",
             "thresholds":{"reviewAt":40,"blockAt":70,"source":"DEFAULT","version":0,"future":1},
             "notAnalyzed":[
               {"layer":"ON_CHAIN","capability":"PRICES","reason":"CAPABILITY_MISSING","textKey":"score.notAnalyzed.capability_missing"},
               {"layer":"THREAT_INTEL","capability":null,"reason":"NOT_CONFIGURED"}],
             "scoreBreakdown":{"method":"INDICATOR_SUM","riskScore":45,"futureBreakdownField":"kept",
               "layers":[
                 {"layer":"ENTITY_LABELS","status":"COMPLETE","statusReason":null,"counted":true,"findings":1,"rawPoints":50,
                  "contribution":45,"capped":true,"cappedBy":["ADVERSE_CAP"],
                  "reasons":[{"code":"ENTITY_MIXER","flagType":"ENTITY","points":50,"counted":true,"contextOnly":false,
                              "textKey":"score.reason.entity_mixer","params":{"category":"MIXER","hops":1},"futureReasonField":true}]},
                 {"layer":"ON_CHAIN","status":"NOT_ANALYZED","statusReason":"CAPABILITY_MISSING","counted":false,"findings":0,
                  "rawPoints":0,"contribution":0,"capped":false,"cappedBy":[],"reasons":[]}],
               "arithmetic":{"formula":"sum","adverseRaw":50,"adverseCap":45,"adverseApplied":45,"contextRaw":0,"contextCap":10,
                 "contextApplied":0,"indicatorTotal":45,"blockingScore":100,"sanctionsFloor":0,"nonBlockingMax":99,
                 "sumOfContributions":45,"total":45}}}
            """.formatted(ADDR);

    private static CryptaScreen client(WireServer s) {
        return CryptaScreen.builder().apiKey("csk_test").baseUrl(s.baseUrl()).maxRetries(0).build();
    }

    @Test
    void screenAddressParsesTheScoreExplanation() throws Exception {
        try (WireServer s = new WireServer(Resp.json(200, SAMPLE))) {
            ScreeningResponse r = client(s).screening()
                    .screenAddress(ScreenAddressRequest.builder().address(ADDR).chain("ethereum").build());
            ScoreBreakdown b = r.scoreBreakdown();
            assertEquals("INDICATOR_SUM", b.method());
            assertEquals(2, b.layers().size());
            assertEquals(List.of("ADVERSE_CAP"), b.layers().get(0).cappedBy());
            ScoreReason reason = b.layers().get(0).reasons().get(0);
            assertEquals(50, reason.points());
            assertEquals(Map.of("category", "MIXER", "hops", 1), reason.params());
            assertEquals("NOT_ANALYZED", b.layers().get(1).status());
            assertEquals("CAPABILITY_MISSING", b.layers().get(1).statusReason());
            assertEquals(45, b.arithmetic().total());
            assertEquals(r.riskScore().intValue(), b.arithmetic().total());
            assertEquals("1", r.breakdownVersion());
            assertEquals(2, r.notAnalyzed().size());
            assertNull(r.notAnalyzed().get(1).capability());
            assertEquals("REVIEW", r.thresholdOutcome());
            assertEquals("SCORE_AT_OR_ABOVE_REVIEW", r.thresholdOutcomeReason());
            assertEquals("DEFAULT", r.thresholds().source());
            assertEquals(0L, r.thresholds().version());
        }
    }

    @Test
    void unknownFieldsAreIgnoredAndOlderResultsHaveNoBreakdown() throws Exception {
        String older = "{\"address\":\"" + ADDR + "\",\"chain\":\"ethereum\",\"riskScore\":null,\"scoreBreakdown\":null,"
                + "\"breakdownVersion\":null,\"thresholdOutcome\":null,\"someFutureField\":{\"a\":1}}";
        ScreeningResponse r = JsonUtils.mapper().readValue(older, ScreeningResponse.class);
        assertNull(r.scoreBreakdown());
        assertNull(r.thresholdOutcome());
        assertNull(r.notAnalyzed());
        ScreeningResponse full = JsonUtils.mapper().readValue(SAMPLE, ScreeningResponse.class);
        assertEquals(45, full.scoreBreakdown().riskScore());
    }

    @Test
    void scoreThresholdsAreReadOnlyCalls() throws Exception {
        try (WireServer s = new WireServer(
                Resp.json(200, "{\"reviewAt\":30,\"blockAt\":60,\"source\":\"TENANT\",\"version\":3,\"updatedAt\":null,\"updatedBy\":null,"
                        + "\"defaults\":{\"reviewAt\":40,\"blockAt\":70}}"),
                Resp.json(200, "{\"items\":[{\"action\":\"SET\",\"actor\":\"a\",\"changedAt\":\"2026-12-01T00:00:00Z\",\"version\":3,"
                        + "\"previous\":{\"source\":\"DEFAULT\"},\"current\":{\"reviewAt\":30,\"blockAt\":60,\"source\":\"TENANT\"}}]}"))) {
            CryptaScreen c = client(s);
            ScoreThresholdSettings t = c.settings().getScoreThresholds();
            assertEquals(30, t.reviewAt());
            assertEquals(60, t.blockAt());
            assertEquals("GET", s.requests.get(0).method());
            assertEquals("/api/v1/settings/score-thresholds", s.requests.get(0).rawPath());
            ScoreThresholdAuditPage page = c.settings().getScoreThresholdAudit(5);
            assertEquals(30, page.items().get(0).current().reviewAt());
            assertEquals("/api/v1/settings/score-thresholds/audit", s.requests.get(1).rawPath());
            assertEquals("limit=5", s.requests.get(1).rawQuery());
        }
        assertTrue(Arrays.stream(com.cryptascreen.sdk.resource.SettingsResource.class.getMethods())
                .noneMatch(m -> m.getName().startsWith("set") || m.getName().startsWith("reset")));
    }
}
