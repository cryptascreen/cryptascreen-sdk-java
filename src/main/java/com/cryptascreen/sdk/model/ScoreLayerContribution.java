// Copyright (c) 2024-2026 CryptaCount, Inc.
// SPDX-License-Identifier: MIT
package com.cryptascreen.sdk.model;

import java.util.List;

/**
 * What one layer contributed to the score.
 *
 * @param layer SANCTIONS, SPECIAL_MEASURES, THREAT_INTEL, ENTITY_LABELS or ON_CHAIN
 * @param status COMPLETE, PARTIAL, NOT_ANALYZED or NOT_CONFIGURED
 * @param statusReason reason code when the status is not COMPLETE (nullable)
 * @param counted true when the findings of this layer were counted
 * @param findings number of findings in this layer
 * @param rawPoints points of the counted findings before any limit
 * @param contribution points of the score that come from this layer
 * @param capped true when the contribution is lower than rawPoints
 * @param cappedBy reasons the contribution was limited
 * @param reasons the five largest reasons, largest first
 */
public record ScoreLayerContribution(
        String layer,
        String status,
        String statusReason,
        Boolean counted,
        Integer findings,
        Integer rawPoints,
        Integer contribution,
        Boolean capped,
        List<String> cappedBy,
        List<ScoreReason> reasons
) {

    /**
     * Creates a builder.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link ScoreLayerContribution}. */
    public static final class Builder {
        private String layer;
        private String status;
        private String statusReason;
        private Boolean counted;
        private Integer findings;
        private Integer rawPoints;
        private Integer contribution;
        private Boolean capped;
        private List<String> cappedBy;
        private List<ScoreReason> reasons;

        private Builder() {}

        /**
         * Sets layer.
         *
         * @param v the value
         * @return this builder
         */
        public Builder layer(String v) {
            this.layer = v;
            return this;
        }

        /**
         * Sets status.
         *
         * @param v the value
         * @return this builder
         */
        public Builder status(String v) {
            this.status = v;
            return this;
        }

        /**
         * Sets statusReason.
         *
         * @param v the value
         * @return this builder
         */
        public Builder statusReason(String v) {
            this.statusReason = v;
            return this;
        }

        /**
         * Sets counted.
         *
         * @param v the value
         * @return this builder
         */
        public Builder counted(Boolean v) {
            this.counted = v;
            return this;
        }

        /**
         * Sets findings.
         *
         * @param v the value
         * @return this builder
         */
        public Builder findings(Integer v) {
            this.findings = v;
            return this;
        }

        /**
         * Sets rawPoints.
         *
         * @param v the value
         * @return this builder
         */
        public Builder rawPoints(Integer v) {
            this.rawPoints = v;
            return this;
        }

        /**
         * Sets contribution.
         *
         * @param v the value
         * @return this builder
         */
        public Builder contribution(Integer v) {
            this.contribution = v;
            return this;
        }

        /**
         * Sets capped.
         *
         * @param v the value
         * @return this builder
         */
        public Builder capped(Boolean v) {
            this.capped = v;
            return this;
        }

        /**
         * Sets cappedBy.
         *
         * @param v the value
         * @return this builder
         */
        public Builder cappedBy(List<String> v) {
            this.cappedBy = v;
            return this;
        }

        /**
         * Sets reasons.
         *
         * @param v the value
         * @return this builder
         */
        public Builder reasons(List<ScoreReason> v) {
            this.reasons = v;
            return this;
        }

        /**
         * Builds the record.
         *
         * @return the record
         */
        public ScoreLayerContribution build() {
            return new ScoreLayerContribution(layer, status, statusReason, counted, findings, rawPoints, contribution, capped, cappedBy, reasons);
        }
    }
}
