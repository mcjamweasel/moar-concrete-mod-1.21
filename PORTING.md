# Minecraft 26.x migration

- Preserve the 1.21.x release line.
- Migrate to Java 25, Mojang names and compatible Fabric Loom and Gradle versions.
- Update block registration and data generation APIs.
- Compile and test against stable 26.x releases, grouping compatible releases where verified.
- Validate recipes, loot, models, tags, creative tabs and block interactions on client and server.

No compatibility claims until verified.


## Minecraft 26.1 gameplay validation — 2026-12-07

User tested the JAR from workflow 47924486901. All ten checks passed: launch, creative tab, all 16 colours, textures/models, placement/orientation, crafting, stonecutting, mining drops, fence/wall connections, gate/button functionality. Dedicated server and other Minecraft versions are not yet runtime validated.


## Shared 26.1 JAR validation
User tested the same artifact from run 47930506347 on 26.1.1 and 26.1.2. All six checks on each passed: launch, creative tab and blocks, textures/models, crafting/stonecutting, mining drops, placement/interactions. Original 26.1 gameplay passed on the preceding build; shared artifact differs in Minecraft metadata. Dedicated server and existing saves remain unverified.

## Minecraft 26.2 and 26.3 runtime validation

26.2: user reported initial runtime success on artifact 16112548537 from run 47937335364. Dedicated server world startup and clean shutdown passed in run 47943620253.

26.3: user tested artifact 16115241501 from run 47943020534 (commit c8578cf). Nine checks passed: world creation/loading, creative tab, placement/textures, crafting, stonecutting, recipe book unlocks, wall/fence connectivity, gates/buttons, save/reload. Block drops not confirmed; no failures reported. Dedicated server world startup and clean shutdown passed.

Run 47943620253 passed all five version jobs. Runtime-only builds for 26.2 and 26.3 still use temporary CI source transformations and exclude datagen classes. Native datagen restoration and permanent integration remain outstanding. No release published.

## 26.3 slab loot regression

User found both double slab types dropped only one item. Official 26.3 vanilla loot tables use modifier/type/condition/match_block/state rather than the previous functions/function/conditions/block_state_property/properties format. Commit e3e9173 adapts all 32 slab tables during CI. All five jobs passed in run 47944330785. User tested artifact 16116092626: single and double concrete slabs and concrete brick slabs all dropped the correct quantities (4/4). All ten original gameplay categories now have passing results across the two candidate builds; full regression of the final release remains pending. Audit other loot tables and 26.2 compatibility before release.


## Native datagen and RC1 — 2026-12-08

Historical runtime-only workarounds above have been superseded. Permanent registry lookups and raw tag builders are shared across all targets. Gradle generates a 26.3 recipe provider signature adapter from the shared recipe definitions and selects Loader 0.19.3 for the default 26.3 configuration. Native datagen succeeds on all five versions (run 47958186780). Clean native builds without JSON transformations passed run 47958819739 after a Maven Central HTTP 429 retry. Automated resource completeness, packaged JSON, slab definitions, recipe advancements and dedicated server tests passed all matrix targets in run 47959849899.

RC1 packaging run 47960450651 produced artifacts 16123552682 (26.1.x), 16123636595 (26.2), 16124260076 (26.3). Separate 26.1.2 validation hit HTTP 429 and was requested to rerun. The final shared 26.1.x artifact must be tested on all three patch versions; separate matrix builds are not proof of binary compatibility. Final client regression, existing-world compatibility and minimum-loader validation remain pending. The 26.2 FreeType dependency workaround remains in CI. No release has been published.

Final client checklist: launch, create/load world, creative tab and all 16 colours, textures/models, placement/orientation, crafting, stonecutting, recipe unlocks, normal block drops, both single/double slab types, wall/fence connections, gate/button operation, save/reload. Test a backup of an existing world, never the only copy. Record Minecraft, Loader, Fabric API and artifact ID with results.

## RC1 Minecraft 26.3 final client regression — 2026-12-08

User reported all 15 checks passed on RC1: launch, create/load world, creative tab and all colours, textures/models, placement/orientation, crafting, stonecutting, recipe unlocks, normal drops, single/double concrete slab drops, single/double brick slab drops, wall/fence connectivity, gates/buttons, save/reload, and loading a backup of an existing world. No failures reported. Loader/API versions not supplied; minimum-loader compatibility remains unverified. Other RC1 client targets and release approval remain pending.

## RC1 Minecraft 26.2 final client regression — 2026-12-08

User reported all 15 checks passed: launch, create/load world, creative tab and all colours, textures/models, placement/orientation, crafting, stonecutting, recipe unlocks, normal drops, single/double concrete slab drops, single/double brick slab drops, wall/fence connectivity, gates/buttons, save/reload and loading a backup of an existing world. No failures reported. Loader/API versions not supplied; minimum-loader compatibility remains unverified. Shared 26.1.x RC1 client validation and release approval remain pending.

## RC1 shared 26.1.x final client regression — 2026-12-08

User reported all 15 checks passed independently on 26.1, 26.1.1 and 26.1.2 using the shared RC1 candidate: launch, create/load world, creative tab and all colours, textures/models, placement/orientation, crafting, stonecutting, recipe unlocks, normal drops, single/double concrete and brick slab drops, wall/fence connectivity, gates/buttons, save/reload and loading a backup of an existing world. Combined with 26.2 and 26.3, final RC1 client results are 75/75 passes. Three distributable builds are validated by user gameplay testing. Loader/API versions not supplied; minimum-loader validation and final release packaging/approval remain outstanding. No release published.

## Minecraft 26.4 compatibility — 2026-12-08

Run 48130823081 (#57), commit 4e3dc81844e9f453d381b0b273470237ec516cf7, passed all six jobs. 26.4 uses Loom 1.19.7 / Gradle 9.8.1 in the isolated CI probe, shared 26.3 recipe adapter and Fabric Loader 0.20.0. Native datagen, resource audit and dedicated server smoke passed. Client testing and cross-version binary sharing remain unverified. Translation generator covers 16 additional locales; linguistic review and explicit packaged locale audit remain outstanding. No publication.

## RC2 and shared binary probe

Run 48137793716 (#59) passed all six jobs including packaged locale audits (17 locales, 145 keys each). Run 48138723595 (#60) passed all seven jobs including a 26.3 compiled JAR with Minecraft metadata extended to 26.4, on a 26.4 dedicated server. This is a server smoke test only; client gameplay and shared resource equivalence remain unverified. The probe artifact is experimental, not a published release. Linguistic review remains outstanding.

### Shared RC2 client validation (2026-12-08)

User tested shared artifact 16203178569 from run 48138723595 on Minecraft 26.3 (Fabric API 0.168.0+26.3) and 26.4 (Fabric API 0.169.2+26.4). Both passed all 17 checks: launch, world creation/loading, creative tab/all colours, textures/models, placement/orientation, crafting, stonecutting, recipe unlocks, normal drops, both concrete slab drop cases, both brick slab drop cases, wall/fence connectivity, gates/buttons, save/reload, existing backup world, en_gb Grey names and another supported locale. 34/34 passed. Loader versions not reported. Proceed with three candidate binaries; remaining RC2 regression on 26.1.x and 26.2, linguistic review and permanent shared packaging. No publication.

### Remaining RC2 client regression (2026-12-08)

User marked all 17 checks passed on each of 26.1, 26.1.1, 26.1.2 (shared artifact 16204220070) and 26.2 (artifact 16203243211), run 48138723595. Notes: fabric-api-0.161.1+26.2; fabric-api-0.155.4-26.1.2 (as reported). Other API and loader versions not specified. Total RC2 client regression: 102/102 passed across six versions. Permanent shared packaging and linguistic review remain outstanding. No publication.

## Final 2.0.0 build

Run 48165885963 (#64) passed shared packaging and native JSON equivalence. Metadata cleanup and translation refinements passed run 48167806006 (#67). Final build commit 6b56263432ad59e972052e5ad47e99d769ffe940 passed all seven jobs in run 48168779432 (#69). Intended distribution artifacts (ZIP archive IDs and SHA-256 archive digests):

- 26.1.x: 16220334877 — c1c4ea20ab36721269c864ac870c99756efae7fcd5bcad1f7bb1d711dee849ba
- 26.2: 16221547585 — 8fb90dc9eb772b483add05ec1729652246c5d4ad26182343ca0f7907b723d30e
- 26.3/26.4: 16220957118 — 56a5793ce6c8dea053c09c59851930cec271000ce59e49e50dffc69a9b31148a

Separate 26.3 and 26.4 artifacts are validation intermediates, not intended for distribution. Archive digests are not inner JAR checksums. RC2 client regression was 102/102; final binaries passed CI but have not been manually client-tested. Native-speaker review and minimum loader testing remain unverified. Await final client smoke tests and explicit publication approval. No releases published.

### Final client smoke tests (2026-12-08)

User reports PASS for all four final 2.0.0 smoke test targets: 26.1.x, 26.2, 26.3 and 26.4, using the intended distribution artifacts from run 48168779432. Final client smoke tests 4/4; RC2 regression 102/102; final CI 7/7. Ready for explicit release approval. Native-speaker proofreading and minimum loader testing remain unverified. Original and backup branches untouched; no publication authorized or performed.
