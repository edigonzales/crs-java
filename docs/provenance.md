# Herkunft

Gradle Wrapper 9.9.3, Mirror- und Buildkonfiguration sowie die Struktur der
Entwicklungsanweisungen stammen aus
[Raster Java, Stand 3d3a7bb](https://github.com/edigonzales/raster-java/tree/3d3a7bb).
Beide Projekte stehen unter der [MIT-Lizenz](../LICENSE) von Stefan Ziegler.
Der Wrapper stammt von Gradle und steht unter der
[Apache-Lizenz 2.0](https://github.com/gradle/gradle/blob/v9.9.3/LICENSE).

GeoKeys, CrsCatalog, der interne WKT-Parser, die Tests und der
[Katalog](../src/main/resources/ch/so/agi/crs/crs.tsv) stammen aus derselben
Raster-Revision. Die Definitionen basieren auf dem EPSG Geodetic Parameter
Dataset v12.029 (2. Oktober 2025), Eigentümer IOGP.
[EPSG-Nutzungsbedingungen](https://epsg.org/terms-of-use.html).
WKT-Referenzen stammen aus PROJ 9.8.1 und GDAL 3.13.3. Zusätzliche
WKT1-Varianten für 2056, 3857 und 25832 stammen aus GeoTools 35.1.
