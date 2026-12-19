---
name: crs-correctness
description: Prüfe EPSG-Katalog, GeoKeys, WKT und getrennte CRS-Komponenten.
---

Vergleiche WKT1 und WKT2 sowie GeoKeys mit unabhängigen GDAL-Referenzen.
Prüfe explizite Basis-CRS, Datum, Einheiten, Parameter und Achsen. Ein Name
oder eine EPSG-ID allein genügt nicht. Unterscheide fehlende, ungeklärte und
abweichende Höhenbezüge. Prüfe ungültige Längen, Verweise und Duplikate,
unbekannte gültige Schlüssel und die Unveränderlichkeit der Rohdaten.
