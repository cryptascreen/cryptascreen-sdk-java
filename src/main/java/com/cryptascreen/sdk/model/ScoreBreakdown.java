// Copyright (c) 2024-2026 CryptaCount, Inc.
// SPDX-License-Identifier: MIT
package com.cryptascreen.sdk.model;

import java.util.List;

/**
 * Per-layer explanation of riskScore; the layer contributions add up to arithmetic.total.
 *
 * @param method BLOCKING_OVERRIDE, SANCTIONS_FLOOR, INDICATOR_SUM, NO_SCORED_FINDINGS or UNDETERMINED
 * @param riskScore the score (nullable)
 * @param layers one entry per layer, in a fixed order
 * @param arithmetic how the contributions combine into the score
 */
public record ScoreBreakdown(
        String method,
        Integer riskScore,
        List<ScoreLayerContribution> layers,
        ScoreArithmetic arithmetic
) {

    /**
     * Creates a builder.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link ScoreBreakdown}. */
    public static final class Builder {
        private String method;
        private Integer riskScore;
        private List<ScoreLayerContribution> layers;
        private ScoreArithmetic arithmetic;

        private Builder() {}

        /**
         * Sets method.
         *
         * @param v the value
         * @return this builder
         */
        public Builder method(String v) {
            this.method = v;
            return this;
        }

        /**
         * Sets riskScore.
         *
         * @param v the value
         * @return this builder
         */
        public Builder riskScore(Integer v) {
            this.riskScore = v;
            return this;
        }

        /**
         * Sets layers.
         *
         * @param v the value
         * @return this builder
         */
        public Builder layers(List<ScoreLayerContribution> v) {
            this.layers = v;
            return this;
        }

        /**
         * Sets arithmetic.
         *
         * @param v the value
         * @return this builder
         */
        public Builder arithmetic(ScoreArithmetic v) {
            this.arithmetic = v;
            return this;
        }

        /**
         * Builds the record.
         *
         * @return the record
         */
        public ScoreBreakdown build() {
            return new ScoreBreakdown(method, riskScore, layers, arithmetic);
        }
    }
}
