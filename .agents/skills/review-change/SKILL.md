---
name: review-change
description: Prüfe eine Änderung oder einen beauftragten Auditstand in crs-java unabhängig auf fachliche Korrektheit, API, Verbraucher, Herkunft und Abnahmebelege.
---

# Unabhängiger Review

Lies Auftrag, [AGENTS.md](../../../AGENTS.md), [Roadmap](../../../docs/roadmap.md)
und die einschlägigen Skills im eigenen Kontext. Verändere den Prüfstand
nicht und beauftrage keinen weiteren Review.

- Vergleiche bei Änderungen den Arbeitsbaum mit dem übergebenen Basiscommit.
  Prüfe Index, ungestagte Änderungen und neue, auch unversionierte Dateien.
  Bei einem Audit benenne den vollständigen geprüften Stand.
- Verfolge geänderte Ergebnisse bis zum öffentlichen Aufruf. Prüfe etwa,
  ob dieselbe Kombination aus Lage und Höhe in Raster Java über GeoKeys
  und in Pointcloud Java über LAS-WKT konsistent identifiziert wird.
  Kennzeichne ungetestete Verbraucher ausdrücklich.
- Prüfe bei fachlichen Änderungen auch Gegenbeispiele mit korrekter Kennung
  und widersprüchlichen Parametern. Gleiche Dokumentation, Herkunft,
  Fehlerverhalten, Laufzeitabhängigkeiten, JAR-Inhalt und die relevanten
  JVM-, GDAL- und Native-Belege ab. Führe gezielte Prüfungen bei konkreten
  Risiken aus und unterscheide eigene Läufe von übernommenen Ergebnissen.
- Berichte priorisierte Befunde mit Datei und Stelle, reproduzierbarem
  Beispiel, Auswirkung und kleinstmöglicher Korrektur. Schliesse mit
  Prüfungen, offenen Risiken und Gesamturteil. Nenne fehlende Belege,
  auch wenn du keinen Produktfehler gefunden hast.
