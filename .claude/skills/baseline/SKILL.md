---
name: baseline
description: Baseline check in MT_SW_APP - the owner clicks testBuild then testFull in Android Studio; this reads the logs and reports pass or fail.
disable-model-invocation: true
---

# baseline (MT_SW_APP)

Agent nie buduje i nie testuje. Sprawdzenie robi właściciel w menu Android Studio: najpierw **testBuild**, potem **testFull** (po zmianach w przeglądarce także **webRelease**, po zmianie `project.yml` lub nowych plikach iPhone'a **iosXcode**).

1. Przed prośbą o kliknięcie: po zmianie tekstów `python3 scripts/sort-strings.py`; po dodaniu lub usunięciu plików aplikacji Android `python3 scripts/spike-gen-android-apps.py`.
2. Napisz tylko, którą pozycję kliknąć.
3. Po kliknięciu przeczytaj `build/logs/testBuild.log` i `testFull.log` od końca, tylko błędy.
4. Odpowiedz po polsku jednym zdaniem: przeszło albo co nie przeszło i gdzie.
