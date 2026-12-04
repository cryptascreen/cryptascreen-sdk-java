// Copyright (c) 2024-2026 CryptaCount, Inc.
// SPDX-License-Identifier: MIT
package com.cryptascreen.sdk.model;

/**
 * A layer or capability that was not analyzed. This is never a low-risk result.
 *
 * @param layer the layer that was not analyzed
 * @param capability capability that was not available (nullable)
 * @param reason why it was not analyzed
 * @param textKey key for a localized text of the reason
 */
public record NotAnalyzedItem(
        String layer,
        String capability,
        String reason,
        String textKey
) {

    /**
     * Creates a builder.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /** Builder for {@link NotAnalyzedItem}. */
    public static final class Builder {
        private String layer;
        private String capability;
        private String reason;
        private String textKey;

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
         * Sets capability.
         *
         * @param v the value
         * @return this builder
         */
        public Builder capability(String v) {
            this.capability = v;
            return this;
        }

        /**
         * Sets reason.
         *
         * @param v the value
         * @return this builder
         */
        public Builder reason(String v) {
            this.reason = v;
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
         * Builds the record.
         *
         * @return the record
         */
        public NotAnalyzedItem build() {
            return new NotAnalyzedItem(layer, capability, reason, textKey);
        }
    }
}
