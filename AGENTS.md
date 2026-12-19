# Repository-Anweisungen

CRS Java identifiziert und vergleicht Koordinatenreferenzsysteme aus GeoKeys
und WKT. Die ersten Verbraucher sind Raster Java und Pointcloud Java.
[Roadmap](docs/roadmap.md), [API und Build](README.md) und
[Herkunft](docs/provenance.md) beschreiben den aktuellen Umfang.

## Arbeitsweise

- Prüfe Branch, Ausgangscommit, Index, Arbeitsbaum, betroffene Aufrufer und
  Tests. Arbeite auf einem eigenen Branch und bewahre fremde Änderungen.
  Merge, Push, externe Publikation und Änderungen an anderen Repositories
  benötigen einen ausdrücklichen Auftrag.
- Bearbeite nur beauftragte Etappen in ihrer Reihenfolge. Schliesse jede
  einzeln ab. Bei mehreren beauftragten Etappen fahre anschliessend ohne
  Zwischenfreigabe fort. Dokumentiere einen unauflösbaren Blocker im
  [Etappenprotokoll](docs/implementation-log.md) und halte an.
- Prüfe Herkunft und Nutzungsbedingungen von Katalogdaten, WKT-Varianten
  und übernommenem Code. Erhalte erforderliche Hinweise.

## Architektur

- Ein Gradle-Projekt mit Groovy DSL und Wrapper. Build und Native Image
  verwenden JDK 25, das Bibliotheks-JAR setzt Java 21 voraus. Verwende
  direkte JDK-APIs ohne externe Laufzeitabhängigkeiten. Halte öffentliche
  Typen klein, unveränderlich und parallel lesbar.
- Jede neue Klasse, Abhängigkeit, Buildaufgabe und Abstraktion braucht einen
  konkreten Verbraucher. Vermeide eine zweite Modellschicht, automatische
  Provider-Suche, Reflection und dynamische Registrierung.
- `GeoKeys` validiert die Struktur und erhält die Parameter. `CrsCatalog`
  identifiziert die Komponenten anhand des [kleinen Katalogs](src/main/resources/ch/so/agi/crs/crs.tsv).
  `Wkt` bleibt intern. Erweiterungen des eingebetteten Bestands benötigen
  einen belegten Anwendungsfall. Nutze für projektspezifische Definitionen
  zuerst die vorhandene TSV-Ergänzung.
- Unterscheide fehlende, ungeklärte und abweichende Komponenten. Erfinde
  keine Kennungen oder Einheiten. Überlasse Raster Java und Pointcloud Java
  die Entscheidung, ob eine konkrete Operation zulässig ist. Datei-I/O für
  LAS und TIFF, Bandsemantik, Koordinatentransformation und Achsentausch
  gehören ausserhalb dieser Bibliothek.

## Etappenabschluss

1. Prüfe den vollständigen Diff samt neuen Dateien, Dokumentation und
   betroffenen Beispielen. Verwende JUnit, Gradle-Testselektion und
   Standardberichte. Dokumentiere tatsächliche Befehle, Ergebnisse,
   Abweichungen und offene Punkte im Etappenprotokoll.
2. Für C0 genügen Build und Struktur. Ab C1 gelten
   `./gradlew clean check assemble nativeTest`, eine echte Java-21-JVM
   und die fachlichen Referenzen der Roadmap. Prüfe ab C2 das ausgelieferte
   JAR auch in einem externen Native-Verbraucher. Die Bibliothek liefert
   ihre benötigten Ressourcen selbst.
3. Beauftrage einen unabhängigen Review in einem separaten Agentenkontext.
   Übermittle Auftrag, Repository-Pfad, Basiscommit, aktuellen Stand sowie
   die Pfade zu dieser Datei und `review-change`. Warte auf alle Befunde.
   Ohne unabhängigen Review bleibt die Etappe offen.
4. Führe danach das Vereinfachungsreview am selben unveränderten Stand
   durch. Korrigiere relevante Befunde und fehlgeschlagene Prüfungen.
   Wiederhole die betroffenen Prüfungen und beide Reviews nach Korrekturen.
5. Sobald die Pflichtprüfungen bestanden und alle relevanten Befunde
   behoben oder nachvollziehbar widerlegt sind, aktualisiere Protokoll
   und Statusangaben und committe die abgeschlossene Etappe.

## Skills für Codex und OpenCode

Diese Datei und `.agents/skills/<name>/SKILL.md` sind die gemeinsame
Quelle. Verwende die Repository-Skills ab dem jeweiligen Auslöser. Lies
bei Namenskonflikten oder fehlender Erkennung die hier verlinkte Fassung.
Starte im Repository-Stamm. Lege keine werkzeugspezifischen Kopien an.

- [simplify-change](.agents/skills/simplify-change/SKILL.md) vor grösseren
  Entwürfen, neuen Abstraktionen und nach dem unabhängigen Review.
- [crs-correctness](.agents/skills/crs-correctness/SKILL.md) bei Katalog,
  WKT, GeoKeys, Identifikation, Vergleich und Fehlerfällen.
- [native-image](.agents/skills/native-image/SKILL.md) ab C1 sowie bei
  Änderungen an Produktcode, JDK, Build, Ressourcen oder Abhängigkeiten.
- [review-change](.agents/skills/review-change/SKILL.md) für die unabhängige
  Prüfung vor jedem Etappenabschluss und bei beauftragten Audits.
