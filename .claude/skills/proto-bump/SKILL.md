---
name: proto-bump
description: Change the org.meshtastic:protobufs pin in MT_SW_APP — to a tagged release or a commit snapshot — adapt call sites and audit the new fields. The owner verifies with testBuild and testFull; no pull request.
disable-model-invocation: true
---

> **MT_SW_APP (nasz fork):** pierwszeństwo mają `CLAUDE.local.md` i `AGENTS.md` → „Fork workflow”. Agent nie buduje, nie testuje, nie uruchamia aplikacji i nie wysyła na GitHub; nie tworzy pull requestów ani gałęzi z `origin`. Kroki z tego pliku, które to nakazują, pomija i mówi właścicielowi, co kliknąć.

# proto-bump

Changes the upstream Meshtastic protobufs Maven pin. Protobuf models are **not** generated in this repo — they come from `org.meshtastic:protobufs` (Square Wire–built KMP models), pinned as `meshtastic-protobufs` in `gradle/libs.versions.toml`. A bump is a catalog edit + verification, never a hand-edit of generated proto.

> **Renovate already does routine bumps.** It watches for both tagged releases and commit snapshots (`.github/renovate.json` accepts only `X.Y.Z` and `X.Y.Z.N-g<sha>-SNAPSHOT`) and automerges them. Use this skill when a bump needs call-site adaptation, or to pin a specific upstream commit before Renovate picks it up.

## The two version forms

| | Tagged release | Commit snapshot |
|---|---|---|
| Version | `X.Y.Z` | `X.Y.Z.N-g<sha>-SNAPSHOT` (`N` commits after tag `vX.Y.Z`, at `<sha>`) |
| Source | Maven Central | Central's snapshot repo, which must be declared under `repositories:` in `project.yaml` (none is declared on this branch; add it with the first snapshot pin) |
| Published | on each protobufs release | on every protobufs `master` push that touches a `.proto` or `packages/kmp/` |
| Mergeable | yes | yes; `main` routinely pins one |

A commit snapshot sorts above its base tag and below the next release, so it outranks the tagged `protobufs` that `takpacket-sdk` and other dependencies carry transitively and the Toolchain resolves the pin without a forced version. Never pin a bare `-SNAPSHOT` or a legacy hyphen-SHA snapshot (`2.7.26-678281c-SNAPSHOT`).

## Steps

1. Read the current pin. Pick the target: a tag from https://github.com/meshtastic/protobufs/releases, or the snapshot for the protobufs commit you need (`git describe --tags --long` on that commit gives `vX.Y.Z-N-g<sha>`, written `X.Y.Z.N-g<sha>-SNAPSHOT`).
2. Set `meshtastic-protobufs = "<version>"`.
3. **Verify** (below), including `./kotlin test`.
4. **Audit** the new additive surface (below).
5. Commit locally, in Polish. Leave `values/schema_strings.xml` alone: the `Protobufs Bump` workflow comments on the PR with the upstream PRs, the `.proto` delta and the settings strings that change, and the `scheduled-updates` run the merge triggers on `main` regenerates the file. Run `./kotlin run -m schema-strings -- .` only when a call site in this PR needs a new `schema_` key.

## Verification (don't skip the tests)

The owner clicks **testBuild** and **testFull** in Android Studio; read the errors in `build/logs/`. What those runs must cover:

- `./kotlin build -p jvm -p android -p iosSimulatorArm64`: a compile of every proto-consuming module (`core/*`, `feature/*`). It catches *compile-time* breaking changes (renamed/removed fields, changed oneof shapes).
- **`./kotlin test -p jvm -p android`**: a dependency that resolves a different `protobufs` on the runtime classpath than the one compiled against fails only here, as `NoSuchFieldError`/`NoSuchMethodError` on the proto classes. the build and `./kotlin check detekt lint` do not catch it.

Triage each compile/test failure: adapt this repo's call sites, or, if a break is unexpected, stop and report rather than papering over it.

## Audit the new additive surface (recommended)

New proto versions usually add fields/messages the app doesn't consume yet. Diff the new surface against current usage and list what became implementable. Verify each reference directly: automated gap-lists for this repo are often wrong. Treat the list as candidates, not facts; don't implement them in this PR unless asked.

## Guardrails

- Never hand-edit or vendor generated proto — this repo consumes the Maven artifact only.
- Keep the change minimal: a catalog edit plus necessary call-site adaptations, not a feature.
- Work on `main`, one local commit in Polish; no pull request, no upload.
