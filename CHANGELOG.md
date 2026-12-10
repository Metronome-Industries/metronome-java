# Changelog

## [0.10.0](https://github.com/Metronome-Industries/metronome-java/compare/v0.9.0...v0.10.0) (2026-12-10)


### Features

* add fields and endpoint to support payment gated subscriptions ([27165f3](https://github.com/Metronome-Industries/metronome-java/commit/27165f3f9f53e4493b3eb0d76ed92bb79672520c))


### Bug Fixes

* **client:** reject empty bearer tokens ([#10](https://github.com/Metronome-Industries/metronome-java/issues/10)) ([e98bbad](https://github.com/Metronome-Industries/metronome-java/commit/e98bbade12262e271a882bf1fd104528f9f432b2))


### Chores

* promote SDK changes from staging ([82b17d2](https://github.com/Metronome-Industries/metronome-java/commit/82b17d2d08b1190b79c24136f30c3f3c9b3dc944))
* promote SDK changes from staging ([5e1c00e](https://github.com/Metronome-Industries/metronome-java/commit/5e1c00e88391fb67b7c2a1aad8d7d4764babf6b7))

## [0.9.0](https://github.com/Metronome-Industries/metronome-java/compare/v0.8.0...v0.9.0) (2026-12-04)


### Features

* **api:** [ORCH-1956] AWS Concurrent Agreements: account ID and License ARN on contract CBPCs ([3732101](https://github.com/Metronome-Industries/metronome-java/commit/37321010059c3b6e2a3d7cbfade22e6a90c7393b))
* **api:** add and update stripe_metadata on contract edit behind a feature flag ([a26482a](https://github.com/Metronome-Industries/metronome-java/commit/a26482ae628e55cbd568621ce751e33533b5c84a))
* **api:** add stripe_customer_id filter to list customers ([807c983](https://github.com/Metronome-Industries/metronome-java/commit/807c9834ce6fc03757969be70414c0de037cfbe2))
* **api:** add unbillable_invoices_configuration to create customer billing provider configurations ([d18af76](https://github.com/Metronome-Industries/metronome-java/commit/d18af766b2eb4b6425a527ddfe6fa46be8ee2677))
* **api:** add unbillable_invoices_configuration to customer billing provider configurations ([21b8f19](https://github.com/Metronome-Industries/metronome-java/commit/21b8f19775320c74c761ea773af5887af779cf1a))


### Bug Fixes

* **go:** encode path parameters with Metronome generator ([9488da6](https://github.com/Metronome-Industries/metronome-java/commit/9488da6be8ba643f3abd14a2cfe7964dc702a84b))


### Chores

* promote SDK changes from staging ([edf8d79](https://github.com/Metronome-Industries/metronome-java/commit/edf8d796253e0894596b9a38a69396a934a7cc75))


### Documentation

* **api:** [ORCH-3407] show billing provider schedule in contract docs ([1600b32](https://github.com/Metronome-Industries/metronome-java/commit/1600b323ff2fbcc67e9fdb2d7e041289fc95782e))

## [0.8.0](https://github.com/Metronome-Industries/metronome-java/compare/v0.7.0...v0.8.0) (2026-10-27)

Adds public API support for quantity-based balances, pricing-unit management, and subscription updates. Contract listing now supports pagination; see the migration guidance below.

### Features

- Set `access_type` to `SPEND` or `QUANTITY` for commit and credit access schedules, and filter commits, balances, and net balances by access type. ([2a0c0d9](https://github.com/Metronome-Industries/metronome-java/commit/2a0c0d93ffc51a85ad7df80a940b2baa1ee00a50))
- Read the units deducted from quantity-based commits through invoice line-item `quantity_consumed`. ([ca76451](https://github.com/Metronome-Industries/metronome-java/commit/ca76451135df9c55cc39a8e1f6138789570c13e9))
- Update a billable metric's display name. ([52f0e09](https://github.com/Metronome-Industries/metronome-java/commit/52f0e0922418fcddef668278d60d5f285054ee3e))
- Create and archive custom pricing units. ([c0beca8](https://github.com/Metronome-Industries/metronome-java/commit/c0beca8941f02a201439b6232bb12c2e88d21e78))
- Read subscription product custom fields in contract responses, and rename subscriptions through contract edits. ([97fc15a](https://github.com/Metronome-Industries/metronome-java/commit/97fc15a99911c4a22663708a4cbfffaffe9818a6)) ([61f48bd](https://github.com/Metronome-Industries/metronome-java/commit/61f48bd08b4120ef528815ccdcd901d4cb139f95))
- Use `CUSTOM_DATE` as the billing-cycle anchor when creating a package. ([ebf2503](https://github.com/Metronome-Industries/metronome-java/commit/ebf250345fe0450a438fd18ad30cb2ecaa94e4db))
- Configure the duration, rate type, and rollover fraction of commits created by prepaid-balance threshold billing. ([0a541ff](https://github.com/Metronome-Industries/metronome-java/commit/0a541ff3af194cf43759dc65d856f1bc8c99c14c))
- Set `include_composite_spend` to include spend from other composite products. ([f0a2385](https://github.com/Metronome-Industries/metronome-java/commit/f0a23852df51a37e2d3f3e23f315a7034c7f7516))
- Supply a `uniqueness_key` when adding a manual balance entry to prevent duplicate adjustments. ([b96e4db](https://github.com/Metronome-Industries/metronome-java/commit/b96e4db0710c0cba2d3a1ba37918c72cc8cc03c3))
- Include historical commit invoices when listing invoices with `include_historical_commit_invoices`. ([9b98982](https://github.com/Metronome-Industries/metronome-java/commit/9b989820dacc15f4c64d942e8f468825d102fad6))

### Documentation

- Clarify that archiving an already archived threshold notification succeeds, and update links to the support portal. ([b3e4930](https://github.com/Metronome-Industries/metronome-java/commit/b3e49305db0070fdfab5ae00e59a58a71708f3d6)) ([d7f92d4](https://github.com/Metronome-Industries/metronome-java/commit/d7f92d451740f001209394587eb70f8a2bc51fdb))

### Breaking changes

- V1 and V2 contract `list` methods now return `ContractListPage` (`ContractListPageAsync` for asynchronous calls) instead of `ContractListResponse`. Update imports and return-type declarations; use `page.items()` for one page or `page.autoPager()` to process every contract. Requests accept `cursor` and `limit` (1–20); a single page contains at most 20 contracts. ([87b159e](https://github.com/Metronome-Industries/metronome-java/commit/87b159e73ba7cb31f779b7ffc903035e5d09b8b4))
- Recurring commit and credit input models now return `Optional<String>` from `accessAmount().creditTypeId()`. Update callers to handle an absent credit type; the documented default is USD cents. ([250eebc](https://github.com/Metronome-Industries/metronome-java/commit/250eebca168efc3a75070f84df0b70c045a9ccd3))
- Manually built response models now require `anchorDate` for recurring commits and credits, and `createdAt` for subscriptions. Supply these fields in response fixtures and custom model construction. ([3a3f408](https://github.com/Metronome-Industries/metronome-java/commit/3a3f4086ba100fee3ca408ef7a14930573a2e5b1)) ([9b98982](https://github.com/Metronome-Industries/metronome-java/commit/9b989820dacc15f4c64d942e8f468825d102fad6))

## [0.7.0](https://github.com/Metronome-Industries/metronome-java/compare/v0.6.0...v0.7.0) (2026-07-31)

### Features

* Add Lifecycle Notification APIs

## 0.6.0 (2026-07-23)

Full Changelog: [v0.5.0...v0.6.0](https://github.com/Metronome-Industries/metronome-java/compare/v0.5.0...v0.6.0)

### Features

* [ORCH-2018] fixes type issues created from breaking gql changes ([8162ede](https://github.com/Metronome-Industries/metronome-java/commit/8162ede82cf0fcaa6a34f0651550267f3728090b))
* Add add_credit_type_conversions field to update_rate_card ([32c888c](https://github.com/Metronome-Industries/metronome-java/commit/32c888c1cab43e02331468269e0ebbec19636e0c))
* Add cost_basis to commits ([9572718](https://github.com/Metronome-Industries/metronome-java/commit/95727184604ffbd6c179d5f57825499cc585fbbe))
* Add daily recurring commit description to docs ([b9771d4](https://github.com/Metronome-Industries/metronome-java/commit/b9771d45888a062e4739e375efb23d9765d7b1bf))
* add stlc SDK generation workflow to api repo ([a38493e](https://github.com/Metronome-Industries/metronome-java/commit/a38493e167a2be2653c9477d11d041b6e7ae2a00))
* Docs: embeddable dashboard doc updates ([6fc1897](https://github.com/Metronome-Industries/metronome-java/commit/6fc1897812a7674fe340faf81027c329cf37c16a))
* Kmd/remove supersede from contract transition ([25c53cb](https://github.com/Metronome-Industries/metronome-java/commit/25c53cbecfd7e2adcf8f8688fe0b7ddb5436c168))
* Plumb applicable_contract_ids in edit customer commit ([a206af0](https://github.com/Metronome-Industries/metronome-java/commit/a206af0e74b2b529e4829099e98aebfb6932b5a6))
* **stlc:** configurable CI runner and private-production-repo support in workflow templates ([2572843](https://github.com/Metronome-Industries/metronome-java/commit/25728434c80489718ff1e3ffb18f51eb4d14fd86))


### Bug Fixes

* remove webhook config that overwrites custom code ([d65db1b](https://github.com/Metronome-Industries/metronome-java/commit/d65db1b7757fa72871a0c42772dd53d7b7ca1c5f))


### Chores

* update tracking files for promote workflow ([40aa41e](https://github.com/Metronome-Industries/metronome-java/commit/40aa41ef159692b03bd19e2fc09e5cf65909f0a0))

## 0.5.0 (2026-07-02)

Full Changelog: [v0.4.0...v0.5.0](https://github.com/Metronome-Industries/metronome-java/compare/v0.4.0...v0.5.0)

### Features

* [ORCH-1875] add billing config schedule to api ([95e7b3e](https://github.com/Metronome-Industries/metronome-java/commit/95e7b3edef389cef4ecf232abc556309e5141679))

## 0.4.0 (2026-06-26)

Full Changelog: [v0.3.0...v0.4.0](https://github.com/Metronome-Industries/metronome-java/compare/v0.3.0...v0.4.0)

### Features

* [🪿] Remove `allow-subscriptions-custom-billing-anchor` feature flag ([397ef78](https://github.com/Metronome-Industries/metronome-java/commit/397ef78e3dabd3606699d9cff3d182aa543c1159))
* Add `Action` and `Action_hover` theme color options to embeddable dashboard ([dc1ad88](https://github.com/Metronome-Industries/metronome-java/commit/dc1ad882049469599560fdac0ec400dbf4fd1a49))
* Add alert specifiers to  for `low_remaining_contract_credit_and_commit_balance_reached` threshold notification creation payload ([39cbc8b](https://github.com/Metronome-Industries/metronome-java/commit/39cbc8b5794429e286a361a639681e6e40c3390b))
* Add any_commit_and_credit_ids to override specifier fields ([46e9238](https://github.com/Metronome-Industries/metronome-java/commit/46e923808fc09864121bd3d81bbc45fd9bc67aad))
* add getSubscriptionSeatsHistory to Node SDK ([0abdb68](https://github.com/Metronome-Industries/metronome-java/commit/0abdb689b432de9ad25b410f9ef590ef513b67a8))
* Add notification_metadata to four API endpoints (Anthropic-only) ([9d6f8cc](https://github.com/Metronome-Industries/metronome-java/commit/9d6f8cc2505b368e02391165a8be7f364d806182))
* added created by to commits ([c930b59](https://github.com/Metronome-Industries/metronome-java/commit/c930b592310e556dbf3b24dafc054390e2b237d2))
* **CONN-980:** add contract_id, invoice_type, show_unbillable_invoices to embeddable dashboard API ([5702ec8](https://github.com/Metronome-Industries/metronome-java/commit/5702ec8ef122ad4dd464ace193026c97d24a0096))
* createdBy description specifies excluding system created commits ([f5ca585](https://github.com/Metronome-Industries/metronome-java/commit/f5ca585c93854409cc2c2ea9fcb96399ecfec82a))
* daily recurrence frequency for recurring commits ([a59d59b](https://github.com/Metronome-Industries/metronome-java/commit/a59d59b8948dcf884b7e61362674aba565f53e56))
* Docs: Update v1.yml ([47fbf41](https://github.com/Metronome-Industries/metronome-java/commit/47fbf416e9dbf1a3ca4164b5dcfb84ca830cadd5))
* Revert "[pgs] Remove `allow-subscriptions-custom-billing-anchor` and proration rounding feature flags" ([d03dec2](https://github.com/Metronome-Industries/metronome-java/commit/d03dec261d259798d7e487304ef7ea0fcf9c1c91))
* Revert "Revert "[pgs] Remove `allow-subscriptions-custom-billing-anchor` and proration rounding feature flags"" ([f943c66](https://github.com/Metronome-Industries/metronome-java/commit/f943c6600f55b3116242045dc853debd40498cfd))
* skip seat IDs from balances ([940923e](https://github.com/Metronome-Industries/metronome-java/commit/940923e3267160004a17410cf9ddf4fc59b7b240))
* Update copy ([29736d9](https://github.com/Metronome-Industries/metronome-java/commit/29736d9b3ae735221ae6b9e9a42728bf48b37eb4))


### Chores

* (internal) Add description for threshold balance specifiers fields ([c62a15d](https://github.com/Metronome-Industries/metronome-java/commit/c62a15dc3f07b0bf5a930119c5b29e410476104f))


### Documentation

* add RPS limit and batch recommendation to addRate endpoint ([a1b6cdb](https://github.com/Metronome-Industries/metronome-java/commit/a1b6cdb286db1ad27be80929f228a82ac5e2c3ba))

## 0.3.0 (2026-05-29)

Full Changelog: [v0.2.0...v0.3.0](https://github.com/Metronome-Industries/metronome-java/compare/v0.2.0...v0.3.0)

### Features

* [LAUNCH-2814] editContract returns full edit in the response ([8e77b8c](https://github.com/Metronome-Industries/metronome-java/commit/8e77b8c306f03efae58232e5f5c212ad42e2a0ae))
* [orch-1860] remove all deprecated `/payments/*` endpoints from API ([d1ab06d](https://github.com/Metronome-Industries/metronome-java/commit/d1ab06d44d2a14a933564b1ea19953f66193ea50))
* create contract returns contract data ([ed539ea](https://github.com/Metronome-Industries/metronome-java/commit/ed539ea6b6ae83b498b5669e86d67145e81b89fe))
* nikku-orch-1723-update-create-contract ([c088c2a](https://github.com/Metronome-Industries/metronome-java/commit/c088c2afcc46740dc0b472722797006c135f8e80))


### Chores

* (internal) Add threshold balance specifier to contract create & edit, package create and both contract and package retrievals ([0f7d65f](https://github.com/Metronome-Industries/metronome-java/commit/0f7d65f597e64b05400557623bc7b90832639d3f))

## 0.2.0 (2026-05-18)

Full Changelog: [v0.1.0...v0.2.0](https://github.com/Metronome-Industries/metronome-java/compare/v0.1.0...v0.2.0)

### Features

* [docs] fix typo in "Create a Contract" [1] page ([600193d](https://github.com/Metronome-Industries/metronome-java/commit/600193d33c4ef78f48fa507cf6215a09ea856ac4))
* [orch-383] fix API docs for one-off payment-gated commits ([412ee95](https://github.com/Metronome-Industries/metronome-java/commit/412ee9571e052d2b04e6a0024d56aa808f5f65d7))
* Add alert specifiers to contract create API ([e33fe91](https://github.com/Metronome-Industries/metronome-java/commit/e33fe9101dfb81d93b32b342339370e901444859))
* Add list seat balances API endpoint to SDK ([7428295](https://github.com/Metronome-Industries/metronome-java/commit/74282956660b979ddb3bd1d8fb91a5f0f93f361f))
* Add regenerated_from_invoice_id to getInvoice response ([fa31088](https://github.com/Metronome-Industries/metronome-java/commit/fa3108851c02e19bef1578b509941311d70ea669))
* Add sql_breakdown_granularity flag to product create/edit ([a39dea5](https://github.com/Metronome-Industries/metronome-java/commit/a39dea59c99b49238170af2039ae0c73bf79bcdc))
* **client:** improve logging ([f4f63bd](https://github.com/Metronome-Industries/metronome-java/commit/f4f63bd2d9f850f755892b3601c0c9dace55237e))
* **client:** more robust error parsing ([cfd3350](https://github.com/Metronome-Industries/metronome-java/commit/cfd3350ff91b9c24e16bf35bda2a09aad2850f5c))
* **client:** support proxy authentication ([6b86112](https://github.com/Metronome-Industries/metronome-java/commit/6b86112b433dc242c07c332329a297fb7fcb550a))
* doc updates ([d991d15](https://github.com/Metronome-Industries/metronome-java/commit/d991d15e6b3bad77f424975cdc4453d159f99dd1))
* Limit spend breakdown/seat balances to 100 vals ([5f7aa51](https://github.com/Metronome-Industries/metronome-java/commit/5f7aa516e25572a29c70927c709d39e3a83d30df))
* wip ([f27160d](https://github.com/Metronome-Industries/metronome-java/commit/f27160d5f95c96bc020982cb348b3efa44176051))


### Bug Fixes

* add archived_at to Credit schema (parity with Commit) ([1bc4d80](https://github.com/Metronome-Industries/metronome-java/commit/1bc4d80450f9466d8d48b9e7e8d502d92de6539f))


### Performance Improvements

* **client:** create one json mapper ([112b7d3](https://github.com/Metronome-Industries/metronome-java/commit/112b7d3bd69605a4d694b85d525169ac3899b236))


### Chores

* configure new SDK language ([6e22c4f](https://github.com/Metronome-Industries/metronome-java/commit/6e22c4f5faddb9cb0403bf45b1b5dfb7d23930a8))
* redact api-key headers in debug logs ([ff2221f](https://github.com/Metronome-Industries/metronome-java/commit/ff2221f23f86bf4d54ae81ea45ee50a942f5455b))
* remove duplicated dokka setup ([bf9936a](https://github.com/Metronome-Industries/metronome-java/commit/bf9936a7c9bd317df77ed97b817338f62ebc9e7a))


### Documentation

* clarify forwards compat behavior ([1dcc5f3](https://github.com/Metronome-Industries/metronome-java/commit/1dcc5f3595807cac378399b46a3b1e05992ee3eb))

## 0.1.0 (2026-04-29)

Full Changelog: [v0.1.0-alpha.2...v0.1.0](https://github.com/Metronome-Industries/metronome-java/compare/v0.1.0-alpha.2...v0.1.0)

## 0.1.0-alpha.2 (2026-04-29)

Full Changelog: [v0.1.0-alpha.1...v0.1.0-alpha.2](https://github.com/Metronome-Industries/metronome-java/compare/v0.1.0-alpha.1...v0.1.0-alpha.2)

## 0.1.0-alpha.1 (2026-04-28)

Full Changelog: [v0.0.1-alpha.0...v0.1.0-alpha.1](https://github.com/Metronome-Industries/metronome-java/compare/v0.0.1-alpha.0...v0.1.0-alpha.1)

### Features

* **api:** Adding one skip logic to remove timeout issues for Java list ([4a842ff](https://github.com/Metronome-Industries/metronome-java/commit/4a842ffdb85bbda5436be4e8a9df6a1e3d0656f9))
* Update stainless.yml to include Java configuration logic ([0cf71e8](https://github.com/Metronome-Industries/metronome-java/commit/0cf71e807d200c0129c10047d33a7d0e7cde9069))


### Chores

* sync repo ([18d2460](https://github.com/Metronome-Industries/metronome-java/commit/18d2460d59db79a202932e68bf659a93f3520762))
* update SDK settings ([9b027c8](https://github.com/Metronome-Industries/metronome-java/commit/9b027c8e0cebee6bba7fdbb1138d0d5e68a4bf16))
* update SDK settings ([2a03bb7](https://github.com/Metronome-Industries/metronome-java/commit/2a03bb75c52e0422c9df64d3f9f19939093bcfaf))
