# Etappenprotokoll

## C0 – Build und Arbeitsweise

Ausgang b2fbfac, macOS ARM64, GraalVM 25.0.4.1.1. `./gradlew clean check
assemble dependencies --configuration runtimeClasspath publishToMavenLocal`
mit isoliertem `-Dmaven.repo.local` erfolgreich. Fünf Maven-Artefakte,
keine Laufzeitabhängigkeiten. C0 enthält noch keine Produktklassen.
Die Zeilenenden des Windows-Wrappers sind über Git festgelegt.
`git diff --cached --check`, unabhängiger Review und Vereinfachungsreview
ohne offene Befunde.

## C1 – Übernahme aus Raster Java

`./gradlew clean check assemble nativeTest` mit GraalVM 25 auf macOS ARM64
bestand mit fünf Tests je Lauf. Die README-Aufrufe mit `gdalsrsinfo`
3.13.3 und Temurin 21.0.10 erkannten alle sieben CRS in beiden WKT-Formen.
Implementierung und Tests entsprechen bis auf Paket und Ressourcenpfad
Raster Java 3d3a7bb. Unabhängiger Review, Vereinfachungsreview und
`git diff --cached --check` ohne offene Befunde.

## C2 – Gemeinsame Identifikation und Snapshot-CI

`./gradlew clean check assemble nativeTest publishToMavenLocal` mit isoliertem
Maven-Verzeichnis auf macOS ARM64 bestanden, JVM und Native je 8/8.
`jdeps --print-module-deps` meldet nur java.base. `CheckCrs` mit dem
publizierten JAR bestand unter Temurin 21 sowie nach `javac --release 21`
und `native-image -Ob --no-fallback` unter GraalVM 25 ohne weitere Metadaten.
Alle 14 WKT-Referenzen und LV95 + LN02 aus GeoKeys und Compound-WKT stimmten.
README-Beispiel und fünf lokale Maven-Artefakte geprüft.

Ein Modellwiderspruch wird bereits beim Dekodieren erkannt. Der Test für
widersprüchliche Parameter verwendet deshalb eine unpassende Längeneinheit.
Der erste Review belegte Unterschiede der WKT2-Ensembles bei PROJ 9.4.
Die CI nutzt nun GDAL 3.13.3 und PROJ 9.8.1. Das Linux-Paketpaar wurde mit
`conda create --dry-run` aufgelöst. `actionlint` mit Ausnahme des lokal
unbekannten Felds `queue` sowie separate YAML-Prüfung von `queue: max`
bestanden. Erneute Abnahme, unabhängiger Review und Vereinfachungsreview
ohne offene Befunde. GitHub-Lauf und SOGEO-Upload stehen aus.

## Repository-Anweisungen und Skills nach C2

Ab 5b19648 die gemeinsame Arbeitsweise für Codex und OpenCode konkretisiert.
Die vier Skills trennen Katalog- und Komponentenprüfung, Java- und
Native-Abnahme, unabhängigen Review und Vereinfachungsreview. Die
Entscheidung über die Verwendung unbekannter Angaben bleibt beim
Verbraucher. Keine Änderungen an Produktcode und Build.

`quick_validate.py` aus skill-creator für alle vier Verzeichnisse,
Link- und Ankerprüfung sowie `git diff --cached --check` bestanden.
`./gradlew clean check assemble nativeTest` bestand mit je 8 JVM- und
Native-Tests auf macOS ARM64. `dependencies --configuration runtimeClasspath`
meldete keine externen Abhängigkeiten, `jdeps` nur java.base. Katalog und
Lizenz im JAR geprüft. Der Aufruf aus dem Native-Skill lief mit 14
GDAL-Referenzen (3.13.3, PROJ 9.8.1) und dem zusammengesetzten CRS auf
Temurin 21 und als externes GraalVM-25-Binary. Die von der CI übernommene
Option `--no-fallback` ist auf dieser GraalVM-Version wirkungslos und
erzeugt eine Veraltungswarnung. Unabhängiger Review und anschliessender
Vereinfachungsreview am selben Stand ohne offene Befunde.
