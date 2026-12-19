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
