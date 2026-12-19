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
