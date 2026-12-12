# List.of, Set.of, Map.of

**Kategorie:** Relevante Erweiterungen der Klassenbibliothek

**Einführung: Java 9; [JEP 269](https://openjdk.org/jeps/269).**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- Die of-Factories erzeugen unveränderliche Collections und akzeptieren keine null-Elemente.
- Die zurückgegebenen Collections sind nicht notwendigerweise dieselben Implementierungen wie List.of etc. in anderen JDKs.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

