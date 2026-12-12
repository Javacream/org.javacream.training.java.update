# List.copyOf, Set.copyOf, Map.copyOf

**Kategorie:** Relevante Erweiterungen der Klassenbibliothek

**Einführung: Java 10.**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- copyOf erzeugt eine unveränderliche Momentaufnahme einer bestehenden Collection.
- Bei bereits geeigneten unveränderlichen Collections darf die Implementierung dieselbe Instanz zurückgeben.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

