// Copyright (c) 2024-2026 CryptaCount, Inc.
// SPDX-License-Identifier: MIT
package com.cryptascreen.sdk.model;

/**
 * How the layer contributions combine into riskScore, as plain numbers.
 *
 * @param formula the calculation used, as text
 * @param adverseRaw adverseRaw
 * @param adverseCap adverseCap
 * @param adverseApplied adverseApplied
 * @param contextRaw contextRaw
 * @param contextCap contextCap
 * @param contextApplied contextApplied
 * @param indicatorTotal indicatorTotal
 * @param blockingScore blockingScore
 * @param sanctionsFloor sanctionsFloor
 * @param nonBlockingMax nonBlockingMax
 * @param sumOfContributions sumOfContributions
 * @param total total
 */
public record ScoreArithmetic(
        String formula,
        Integer adverseRaw,
        Integer adverseCap,
        Integer adverseApplied,
        Integer contextRaw,
        Integer contextCap,
        Integer contextApplied,
        Integer indicatorTotal,
        Integer blockingScore,
        Integer sanctionsFloor,
        Integer nonBlockingMax,
        Integer sumOfContributions,
        Integer total
) {

    /**
     * Creates a builder.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link ScoreArithmetic}. */
    public static final class Builder {
        private String formula;
        private Integer adverseRaw;
        private Integer adverseCap;
        private Integer adverseApplied;
        private Integer contextRaw;
        private Integer contextCap;
        private Integer contextApplied;
        private Integer indicatorTotal;
        private Integer blockingScore;
        private Integer sanctionsFloor;
        private Integer nonBlockingMax;
        private Integer sumOfContributions;
        private Integer total;

        private Builder() {}

        /**
         * Sets formula.
         *
         * @param v the value
         * @return this builder
         */
        public Builder formula(String v) {
            this.formula = v;
            return this;
        }

        /**
         * Sets adverseRaw.
         *
         * @param v the value
         * @return this builder
         */
        public Builder adverseRaw(Integer v) {
            this.adverseRaw = v;
            return this;
        }

        /**
         * Sets adverseCap.
         *
         * @param v the value
         * @return this builder
         */
        public Builder adverseCap(Integer v) {
            this.adverseCap = v;
            return this;
        }

        /**
         * Sets adverseApplied.
         *
         * @param v the value
         * @return this builder
         */
        public Builder adverseApplied(Integer v) {
            this.adverseApplied = v;
            return this;
        }

        /**
         * Sets contextRaw.
         *
         * @param v the value
         * @return this builder
         */
        public Builder contextRaw(Integer v) {
            this.contextRaw = v;
            return this;
        }

        /**
         * Sets contextCap.
         *
         * @param v the value
         * @return this builder
         */
        public Builder contextCap(Integer v) {
            this.contextCap = v;
            return this;
        }

        /**
         * Sets contextApplied.
         *
         * @param v the value
         * @return this builder
         */
        public Builder contextApplied(Integer v) {
            this.contextApplied = v;
            return this;
        }

        /**
         * Sets indicatorTotal.
         *
         * @param v the value
         * @return this builder
         */
        public Builder indicatorTotal(Integer v) {
            this.indicatorTotal = v;
            return this;
        }

        /**
         * Sets blockingScore.
         *
         * @param v the value
         * @return this builder
         */
        public Builder blockingScore(Integer v) {
            this.blockingScore = v;
            return this;
        }

        /**
         * Sets sanctionsFloor.
         *
         * @param v the value
         * @return this builder
         */
        public Builder sanctionsFloor(Integer v) {
            this.sanctionsFloor = v;
            return this;
        }

        /**
         * Sets nonBlockingMax.
         *
         * @param v the value
         * @return this builder
         */
        public Builder nonBlockingMax(Integer v) {
            this.nonBlockingMax = v;
            return this;
        }

        /**
         * Sets sumOfContributions.
         *
         * @param v the value
         * @return this builder
         */
        public Builder sumOfContributions(Integer v) {
            this.sumOfContributions = v;
            return this;
        }

        /**
         * Sets total.
         *
         * @param v the value
         * @return this builder
         */
        public Builder total(Integer v) {
            this.total = v;
            return this;
        }

        /**
         * Builds the record.
         *
         * @return the record
         */
        public ScoreArithmetic build() {
            return new ScoreArithmetic(formula, adverseRaw, adverseCap, adverseApplied, contextRaw, contextCap, contextApplied, indicatorTotal, blockingScore, sanctionsFloor, nonBlockingMax, sumOfContributions, total);
        }
    }
}
