# CRS Java

Arbeite auf einem eigenen Branch, prüfe Basiscommit, Index und Arbeitsbaum
und erhalte fremde Änderungen. Nur beauftragte [Etappen](docs/roadmap.md)
in Reihenfolge bearbeiten. Merge, Push und externe Publikation erfordern
einen ausdrücklichen Auftrag.

Ein Gradle-Projekt mit Groovy DSL, JDK 25, Java 21 als Ziel und GraalVM 25.
Verwende direkte JDK-APIs ohne externe Runtime-Dependencies. Halte das
öffentliche Modell klein und unveränderlich. Keine Datei-Reader für LAS oder
TIFF, keine Reprojektion, Achsenvertauschung oder automatische CRS-Ergänzung.
Bewahre Herkunft und Lizenzhinweise.

## Etappenabschluss

1. Prüfe auftragsbezogen Code, Tests, Dokumentation und Diff. Für C0 genügen
   Build und Struktur. Ab C1 sind `./gradlew clean check assemble nativeTest`,
   Java 21 und die fachlichen Prüfungen der Roadmap verbindlich.
2. Beauftrage [review-change](.agents/skills/review-change/SKILL.md) im
   unabhängigen Agentenkontext. Warte auf den Befund. Nutze anschliessend
   [simplify-change](.agents/skills/simplify-change/SKILL.md) auf demselben
   Stand sowie vor grösseren Entwürfen. Bei Korrekturen wiederhole die
   Prüfungen und beide Reviews. Bei unauflösbaren Blockern halte an.
3. Protokolliere tatsächliche Befehle, Ergebnisse und Lücken im
   [Etappenprotokoll](docs/implementation-log.md) und committe die Etappe.

Nutze [crs-correctness](.agents/skills/crs-correctness/SKILL.md) für Katalog,
WKT und GeoKeys sowie [native-image](.agents/skills/native-image/SKILL.md)
für Produktcode, Ressourcen und Build. Verwende JUnit und Standardberichte.
