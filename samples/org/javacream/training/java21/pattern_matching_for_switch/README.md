# Pattern Matching for switch

**Kategorie:** Relevante Spracherweiterungen

**Einführung: Java 21; [JEP 441](https://openjdk.org/jeps/441).**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- switch kann Typ-Patterns und when-Guards verwenden.
- Dominanz und Exhaustiveness werden statisch geprüft; null kann explizit behandelt werden.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

