// Copyright (c) 2024-2026 CryptaCount, Inc.
// SPDX-License-Identifier: MIT
package com.cryptascreen.sdk.model;

/**
 * The score levels that were applied to a result.
 *
 * @param reviewAt score from which the result gets the REVIEW outcome
 * @param blockAt score from which the result gets the BLOCK outcome
 * @param source DEFAULT or TENANT
 * @param version version of the levels; 0 when the standard levels applied
 */
public record ThresholdsApplied(
        Integer reviewAt,
        Integer blockAt,
        String source,
        Long version
) {

    /**
     * Creates a builder.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link ThresholdsApplied}. */
    public static final class Builder {
        private Integer reviewAt;
        private Integer blockAt;
        private String source;
        private Long version;

        private Builder() {}

        /**
         * Sets reviewAt.
         *
         * @param v the value
         * @return this builder
         */
        public Builder reviewAt(Integer v) {
            this.reviewAt = v;
            return this;
        }

        /**
         * Sets blockAt.
         *
         * @param v the value
         * @return this builder
         */
        public Builder blockAt(Integer v) {
            this.blockAt = v;
            return this;
        }

        /**
         * Sets source.
         *
         * @param v the value
         * @return this builder
         */
        public Builder source(String v) {
            this.source = v;
            return this;
        }

        /**
         * Sets version.
         *
         * @param v the value
         * @return this builder
         */
        public Builder version(Long v) {
            this.version = v;
            return this;
        }

        /**
         * Builds the record.
         *
         * @return the record
         */
        public ThresholdsApplied build() {
            return new ThresholdsApplied(reviewAt, blockAt, source, version);
        }
    }
}
