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

Für den Referenzabgleich verwende GDAL 3.13.3 und PROJ 9.8.1 wie in der CI.
Ältere PROJ-Datenbanken können andere Mitglieder der WGS-84- und
ETRS89-Ensembles liefern. Diese WKT2-Varianten bleiben ungeklärt.
`JAVA21` bezeichnet das Java-21-Binary.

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

## Java-API

```java
import ch.so.agi.crs.CrsCatalog;
import ch.so.agi.crs.GeoKeys;
import java.util.OptionalInt;

class Example {
    public static void main(String[] args) throws Exception {
        var catalog = CrsCatalog.load();
        var keys = GeoKeys.projected(2056, OptionalInt.of(5728));
        var id = catalog.identify(keys);
        System.out.println(id.horizontal().orElseThrow().name());
        System.out.println(id.vertical().orElseThrow().name());
    }
}
```

`identify(wkt)` bewahrt den Originaltext. `identify(keys)` prüft die
deklarierten Codes und Schlüssel. `id.compare(other)` vergleicht zwei
Ergebnisse aus demselben Katalog getrennt nach Lage und Höhe. `MATCH`
bedeutet Übereinstimmung und `DIFFERENT` unterschiedliche bekannte Systeme.
Bei `UNKNOWN` fehlt mindestens eine verifizierte Definition.
`verticalDeclared()` unterscheidet einen fehlenden von einem ungeklärten
Höhenbezug. Die Entscheidung über die Zulässigkeit trifft der Aufrufer.

Der Katalog und die GeoKeys sind unveränderlich und können parallel gelesen
werden. Die GeoKey-Methoden `projected` und `geographic` erwarten bereits
geprüfte CRS-Typen. Arrays werden beim Import und Export kopiert.
Ungültige Verzeichnisse und fehlerhafte Katalogdateien führen zu
`IOException`. Die Bibliothek transformiert keine Koordinaten.

## Snapshot

Maven-Koordinaten `ch.so.agi:crs-java:0.1.0-SNAPSHOT` im
[SOGEO-Snapshot-Repository](https://jars.sogeo.services/snapshots).
Mit `./gradlew publishToMavenLocal` kannst du lokal publizieren.

Die [CI](.github/workflows/ci.yml) prüft Pushes und Pull Requests mit
Codeänderungen sowie manuelle Starts. Ausschliessliche Änderungen an
`.md` und `.markdown` sind bei Push und Pull Request ausgenommen.
Nach erfolgreicher CI auf `main` publizieren Push und manueller Start
Snapshots mit JAR, Sources, Javadoc, POM und Gradle Module Metadata.
Anschliessend vergleicht der Workflow alle fünf Downloads mit dem Build.

| GitHub Secret | Gradle-Property |
|---|---|
| `SOGEO_MAVEN_MIRROR_USERNAME` | `sogeoMirrorUsername` |
| `SOGEO_MAVEN_MIRROR_PASSWORD` | `sogeoMirrorPassword` |
| `SOGEO_MAVEN_USERNAME` | `sogeoSnapshotsUsername` |
| `SOGEO_MAVEN_PASSWORD` | `sogeoSnapshotsPassword` |
