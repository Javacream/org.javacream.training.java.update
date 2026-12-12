# Pattern Matching for instanceof

**Kategorie:** Relevante Spracherweiterungen

**Einführung: Java 16; [JEP 394](https://openjdk.org/jeps/394).**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- instanceof kann eine gebundene Pattern-Variable deklarieren und damit Casts vermeiden.
- Die Variable ist nur dort sichtbar, wo der Compiler den erfolgreichen Match garantieren kann.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

