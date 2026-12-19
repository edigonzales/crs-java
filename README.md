# CRS Java

Kleine Java-Bibliothek zur Identifikation und zum Vergleich von
Koordinatenreferenzsystemen aus GeoKeys und WKT. Die
[Roadmap](docs/roadmap.md) zeigt den Aufbau. Reprojektion und ein
vollständiger EPSG-Katalog liegen ausserhalb des Projekts.

## Entwicklung

Verwende JDK 25 und den Gradle Wrapper. Das Bibliotheks-JAR setzt Java 21
voraus. Die Bibliothek hat keine externen Laufzeitabhängigkeiten.

```sh
./gradlew clean check assemble
./gradlew dependencies --configuration runtimeClasspath
```

Gradle verwendet mit `sogeoMirrorUsername` und `sogeoMirrorPassword` aus
den Gradle-Properties den [SOGEO-Mirror](https://jars.sogeo.services/maven-all/)
vor dem Plugin Portal und Maven Central. Ohne beide Angaben genügen die
öffentlichen Repositories. Nur eine Angabe führt zu einem Konfigurationsfehler.

[MIT-Lizenz](LICENSE) · [Herkunft](docs/provenance.md) · [Etappenprotokoll](docs/implementation-log.md)

## Katalog

`CrsCatalog.load()` lädt die eingebetteten Definitionen zu EPSG:2056 (LV95),
21781 (LV03), 4326 (WGS 84), 3857 (Pseudo-Mercator), 25832 (ETRS89 / UTM 32N),
5728 (LN02) und 5729 (LHN95). Der Katalog vergleicht WKT1 oder WKT2 anhand
der hinterlegten Formen. Abweichende Achsen, Einheiten oder Parameter können
eine Identifikation verhindern. WKT1 mit Längengrad zuerst für WGS 84 und
die ungeprüfte GeoTools-LV03-Variante bleiben unbekannt.

`CrsCatalog.load(path)` ergänzt eigene UTF-8-TSV-Zeilen mit eindeutigem
EPSG-Code, Typ (`PROJECTED`, `GEOGRAPHIC` oder `VERTICAL`), Einheit,
kommaseparierten Achsrichtungen, Name und einer oder mehreren WKT-Spalten.
Siehe [Katalog](src/main/resources/ch/so/agi/crs/crs.tsv).
`GeoKeys.of` validiert Verzeichnisse unabhängig vom Katalog.

Für den Abgleich mit GDAL verwende in einem Verzeichnis mit beschreibbarem
temporärem Speicher die folgenden Aufrufe. `JAVA21` bezeichnet das Java-21-Binary.

```sh
./gradlew clean check assemble nativeTest
tmp=$(mktemp -d)
for code in 2056 21781 4326 3857 25832 5728 5729; do
  for fmt in wkt1 wkt2_2019; do
    gdalsrsinfo -o "$fmt" "EPSG:$code" > "$tmp/$code.$fmt"
  done
done
"$JAVA21" -cp 'build/libs/*' src/test/reference/CheckCrs.java "$tmp"
```
