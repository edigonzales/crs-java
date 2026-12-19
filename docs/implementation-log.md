# Etappenprotokoll

## C0 – Build und Arbeitsweise

Ausgang b2fbfac, macOS ARM64, GraalVM 25.0.4.1.1. `./gradlew clean check
assemble dependencies --configuration runtimeClasspath publishToMavenLocal`
mit isoliertem `-Dmaven.repo.local` erfolgreich. Fünf Maven-Artefakte,
keine Laufzeitabhängigkeiten. C0 enthält noch keine Produktklassen.
Die Zeilenenden des Windows-Wrappers sind über Git festgelegt.
`git diff --cached --check`, unabhängiger Review und Vereinfachungsreview
ohne offene Befunde.
