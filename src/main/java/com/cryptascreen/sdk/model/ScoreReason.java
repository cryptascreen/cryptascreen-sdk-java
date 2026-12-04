// Copyright (c) 2024-2026 CryptaCount, Inc.
// SPDX-License-Identifier: MIT
package com.cryptascreen.sdk.model;

import java.util.Map;

/**
 * One reason that contributed points to a layer.
 *
 * @param code machine-readable reason code
 * @param flagType type of the finding the reason comes from
 * @param points points of this reason
 * @param counted true when the points were counted
 * @param contextOnly true when the reason is context only
 * @param textKey key for a localized text of the reason
 * @param params values for the text of the reason, as codes and numbers (nullable)
 */
public record ScoreReason(
        String code,
        String flagType,
        Integer points,
        Boolean counted,
        Boolean contextOnly,
        String textKey,
        Map<String, Object> params
) {

    /**
     * Creates a builder.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link ScoreReason}. */
    public static final class Builder {
        private String code;
        private String flagType;
        private Integer points;
        private Boolean counted;
        private Boolean contextOnly;
        private String textKey;
        private Map<String, Object> params;

        private Builder() {}

        /**
         * Sets code.
         *
         * @param v the value
         * @return this builder
         */
        public Builder code(String v) {
            this.code = v;
            return this;
        }

        /**
         * Sets flagType.
         *
         * @param v the value
         * @return this builder
         */
        public Builder flagType(String v) {
            this.flagType = v;
            return this;
        }

        /**
         * Sets points.
         *
         * @param v the value
         * @return this builder
         */
        public Builder points(Integer v) {
            this.points = v;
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
         * Sets contextOnly.
         *
         * @param v the value
         * @return this builder
         */
        public Builder contextOnly(Boolean v) {
            this.contextOnly = v;
            return this;
        }

        /**
         * Sets textKey.
         *
         * @param v the value
         * @return this builder
         */
        public Builder textKey(String v) {
            this.textKey = v;
            return this;
        }

        /**
         * Sets params.
         *
         * @param v the value
         * @return this builder
         */
        public Builder params(Map<String, Object> v) {
            this.params = v;
            return this;
        }

        /**
         * Builds the record.
         *
         * @return the record
         */
        public ScoreReason build() {
            return new ScoreReason(code, flagType, points, counted, contextOnly, textKey, params);
        }
    }
}
