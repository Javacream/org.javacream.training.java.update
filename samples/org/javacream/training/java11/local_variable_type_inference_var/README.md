# Local Variable Type Inference (var)

**Kategorie:** Relevante Spracherweiterungen

**Einführung: Java 10; [JEP 286](https://openjdk.org/jeps/286).**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- var lässt den Compiler den Typ einer lokalen Variablen aus dem Initializer ableiten.
- Der Typ bleibt statisch und unveränderlich; var ist kein dynamischer Typ.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

