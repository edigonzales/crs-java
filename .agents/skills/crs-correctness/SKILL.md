---
name: crs-correctness
description: Prüfe in crs-java Änderungen an GeoKeys, WKT, Katalogdaten, CRS-Identifikation und Komponentenvergleich gegen unabhängige Referenzen.
---

# CRS-Korrektheit

1. Bestimme Eingabe und erwartete Komponenten. Nutze für gültige Referenzen
   die [GDAL-Probe](../../../README.md#katalog) und dokumentiere GDAL-,
   PROJ- und Katalogversion. Geänderte Datum-Ensembles können WKT2 ändern.
   Prüfe die konkrete Abweichung, bevor du eine weitere Variante akzeptierst.
2. Trenne strukturelle Fehler von gültigen unbekannten Angaben. Prüfe bei
   GeoKeys die Verweise zwischen Verzeichnis, Double- und ASCII-Parametern,
   Längen, Duplikate und ungültige Offsets. Prüfe unbekannte Schlüssel und
   den Schutz vor nachträglicher Änderung der importierten und exportierten
   Arrays. Geordnete Ausgabe muss die Bedeutung der Werte erhalten.
3. Prüfe bei WKT1 und WKT2 neben der Kennung auch Modell, Basis-CRS, Datum,
   Achsen, Einheiten und Projektionsparameter. Verändere in einer bekannten
   Definition gezielt einen Parameter bei unveränderter EPSG-ID. Erhalte den
   Originaltext. Übertrage die Rundungstoleranz des LV95-Projektionszentrums
   nicht pauschal auf andere Parameter.
4. Vergleiche horizontale und vertikale Identität aus demselben Katalog
   getrennt. Prüfe LV95 mit LN02 gegen LN02, LHN95, einen unbekannten
   vertikalen Code und eine fehlende Höhenangabe. Erwarte vertikal
   `MATCH`, `DIFFERENT`, `UNKNOWN` und `UNKNOWN`. Prüfe bei den letzten beiden
   Fällen zusätzlich `verticalDeclared()` und `bothVerticalDeclared()`.
   Ein Name, Dateiname oder eine Bandeinheit belegt kein vertikales CRS.
5. Prüfe für neue Katalogzeilen [Herkunft](../../../docs/provenance.md),
   Typ, Einheit und Achsen gegen die Definitionen. Prüfe bei Änderungen
   am Import auch kollidierende Codes und fehlerhafte Zusatzdateien.

[JUnit-Tests](../../../src/test/java/ch/so/agi/crs/) · [API](../../../README.md#java-api)
