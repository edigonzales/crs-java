# Etappenplan

- **C0** richtet Wrapper, Java-21-Build, lokale Maven-Publikation, Skills
  und Dokumentation ein. Prüfe den Build und die Abhängigkeitsliste.
- **C1** übernimmt GeoKeys, WKT und den kleinen optional erweiterbaren
  Katalog aus Raster Java. Prüfe sieben Definitionen gegen GDAL, die
  vorhandenen Regressionen und die eingebettete Ressource unter Java 21
  und im Native-Test.
- **C2** vereinheitlicht die Identifikation von GeoKeys und WKT für Raster
  und Pointcloud. Ergänze die Serialisierung, Fehlerfälle, einen externen
  Java- und Native-Verbraucher und die CI für fünf Maven-Artefakte.
