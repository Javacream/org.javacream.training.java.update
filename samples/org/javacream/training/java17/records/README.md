# Records

**Kategorie:** Relevante Spracherweiterungen

**Einführung: Java 16; [JEP 395](https://openjdk.org/jeps/395).**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- Records deklarieren kompakt unveränderliche Datenkomponenten mit generiertem Konstruktor und Accessors.
- equals, hashCode und toString werden komponentenbasiert erzeugt; Komponentenreferenzen sind final, enthaltene Objekte nicht automatisch unveränderlich.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

