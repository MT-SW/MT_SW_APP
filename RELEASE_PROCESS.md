# Wydania / Releases

## Po polsku

- Wydajemy tylko na [GitHubie](https://github.com/MT-SW/MT_SW_APP/releases), bez sklepów.
- Numer wersji: `core/model/src/org/meshtastic/core/model/MtswRelease.kt` oraz `versionName` w `apps/android-foss/module.yaml` i `apps/android-google/module.yaml`. `versionCode` musi rosnąć (te same moduły i `android-app.module-template.yaml`).
- Wydanie testowe ma w nazwie `.test.N`; stabilne ma numer testowy 0.
- Przed wydaniem: testy, wersje wydaniowe na każdą platformę, [CHANGELOG.md](CHANGELOG.md) i „Nowości” w aplikacji.
- Opis wydania po polsku i angielsku. Automaty GitHub uruchamiamy tylko ręcznie.

## English

- We release on [GitHub](https://github.com/MT-SW/MT_SW_APP/releases) only, no stores.
- Version number: `core/model/src/org/meshtastic/core/model/MtswRelease.kt` and `versionName` in `apps/android-foss/module.yaml` and `apps/android-google/module.yaml`. `versionCode` must go up (the same modules and `android-app.module-template.yaml`).
- A test release has `.test.N` in its name; a stable one has test number 0.
- Before a release: tests, release builds for every platform, [CHANGELOG.md](CHANGELOG.md) and "What's new" in the app.
- The release description is in Polish and English. GitHub workflows are run manually only.
