# Changelog

## 0.3.0 - 2026-12-04

- Score explanation on `ScreeningResponse`: `scoreBreakdown` (per-layer contributions, reasons, caps and the arithmetic behind `riskScore`), `breakdownVersion` and `notAnalyzed` (layers or capabilities that were not analyzed; never a low-risk result). New records `ScoreBreakdown`, `ScoreLayerContribution`, `ScoreReason`, `ScoreArithmetic` and `NotAnalyzedItem`.
- Score levels applied to a result: `thresholdOutcome` (`BELOW`, `REVIEW`, `BLOCK`), `thresholdOutcomeReason` and `thresholds` (`ThresholdsApplied`).
- The `ScreeningResponse` record has six more components at the end; code that calls its constructor directly must pass them (use the builder). Score levels are read with `settings().getScoreThresholds()` and `getScoreThresholdAudit()`; the public API has no call to change them with an API key, so the SDK does not wrap one.
- All new fields are optional and unknown fields are ignored.

## 0.2.1 - 2026-11-24

Maintenance release. No API changes.

## 0.2.0 - 2026-11-24

First release on Maven Central. Requires Java 17 or later.

- Client for the CryptaScreen customer API: address and bulk screening, async jobs, evaluations and history, sanctions, name screening, wallet sections and exposure, graph, cases and alerts, compliance and intelligence. Every call also has an `Async` variant (`CompletableFuture`).
- `chain` is required on every screening call; `screenBulk`, `screenBulkAsync` and `screenBulkAndWait` take `chains`, one per address. A missing value throws `ValidationException` with `validationCode() == "CHAIN_REQUIRED"`.
- `auth().me()`, `capabilities().get()`, `settings()` (read-only with an API key) and `monitoring()` (monitored wallets and names, overview, breaches).
- Webhooks: `webhooks().list` and `webhooks().getDeliveries` (last 50 deliveries), plus signature verification with `WebhookSignature`. Registering, deleting and testing endpoints is done in the CryptaScreen app.
- Requests go to `https://api.cryptascreen.com`, which routes them by the API key's data region.
