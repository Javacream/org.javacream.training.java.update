# Try-with-Resources mit effektiv finalen Variablen

**Kategorie:** Relevante Spracherweiterungen

**Einführung: Java 9.**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- Eine bereits deklarierte final oder effektiv finale Ressource kann direkt in try(...) stehen.
- Die Ressource wird am Blockende automatisch geschlossen; Suppressed Exceptions bleiben zugänglich.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

