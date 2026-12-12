# Virtual Threads

**Kategorie:** Relevante Erweiterungen der Klassenbibliothek

**Einführung: Java 21; [JEP 444](https://openjdk.org/jeps/444).**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- Virtual Threads sind leichtgewichtige Java-Threads für viele gleichzeitig wartende Aufgaben.
- Sie erhöhen primär die Skalierbarkeit blockierender I/O, nicht die CPU-Rechenleistung.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

