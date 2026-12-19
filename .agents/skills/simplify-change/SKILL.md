---
name: simplify-change
description: Beurteile die Einfachheit von crs-java vor neuen Abstraktionen, grösseren Entwürfen und nach dem unabhängigen Änderungsreview.
---

# Vereinfachung

- Benenne den aktuellen Verbraucher und verfolge seinen Aufruf von
  `GeoKeys.of` oder WKT bis zu `CrsCatalog.identify` und `Identity.compare`.
  Prüfe Aufwand und Fehlermöglichkeiten in Bibliothek und Verbraucher.
- Prüfe, ob ein vorhandener Typ, ein direkter JDK-Aufruf oder eine belegte
  Katalogvariante genügt. Hinterfrage zusätzliche öffentliche Modelle,
  Parser, Abhängigkeiten, Registrierungen und Kompatibilitätspfade.
  Belasse Dateiformate und die Entscheidung über eine konkrete Operation
  beim Verbraucher.
- Erhalte defensive Kopien an öffentlichen Array-Grenzen, prüfbare
  Fehlermeldungen, getrennte Höhenangaben und fachliche Gegenbeispiele.
  Entferne redundante interne Kopien nur bei geklärtem Besitz der Daten.
- Prüfe auch Dokumentation und Build auf doppelte Anweisungen, parallele
  Konfigurationen oder Tests von Tests. Verlinke die massgebliche Quelle.
  Benenne die kleinste tragfähige Lösung und begründe verbleibende Grenzen.

[Architektur](../../../AGENTS.md#architektur) · [Etappenabschluss](../../../AGENTS.md#etappenabschluss)
