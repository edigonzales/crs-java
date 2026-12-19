---
name: native-image
description: Prüfe crs-java ab C1 und bei Änderungen an Java-API, Katalogressourcen, JDK, Build oder Abhängigkeiten auf Java 21 und als GraalVM-25-Native-Image.
---

# Java 21 und Native Image

1. Halte Plattform, Architektur, JVM- und GraalVM-Version fest. Verwende
   `./gradlew clean check assemble nativeTest`. Untersuche mit
   `./gradlew dependencies --configuration runtimeClasspath` und
   `jdeps --print-module-deps` das Laufzeitmodell. Prüfe mit `jar tf` die
   Katalogressource und Lizenz im Bibliotheks-JAR.
2. Erzeuge die WKT-Dateien wie im [Referenzlauf](../../../README.md#katalog).
   Nutze für den [externen Verbraucher](../../../src/test/reference/CheckCrs.java)
   das reguläre JAR. `JAVA21` bezeichnet die Java-21-Programmdatei, `tmp`
   das temporäre Verzeichnis mit den GDAL-Dateien. `javac` und
   `native-image` stammen aus GraalVM 25.
3. Führe ab C2 die Probe wie in der [CI](../../../.github/workflows/ci.yml)
   aus. Der Verbraucher soll ohne lokale Katalogkopie im Klassenpfad,
   Reflection-Konfiguration oder zusätzliche Ressourcenregeln funktionieren.

```sh
version=$(./gradlew -q properties --property version | sed -n 's/^version: //p')
jar="build/libs/crs-java-${version}.jar"
"$JAVA21" -cp "$jar" src/test/reference/CheckCrs.java "$tmp"
javac --release 21 -cp "$jar" -d "$tmp" src/test/reference/CheckCrs.java
native-image -Ob --no-fallback -cp "$tmp:$jar" -o "$tmp/check-crs" CheckCrs
"$tmp/check-crs" "$tmp"
```

Prüfe bei fehlender Ressource zuerst den Inhalt des JARs und den
Ressourcenpfad der Bibliothek. Trenne im [Protokoll](../../../docs/implementation-log.md)
die Ergebnisse auf der JVM, in Native Tests und im externen Binary.
