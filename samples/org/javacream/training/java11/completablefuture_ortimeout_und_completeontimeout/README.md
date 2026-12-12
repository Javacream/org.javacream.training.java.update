# CompletableFuture.orTimeout und completeOnTimeout

**Kategorie:** Relevante Erweiterungen der Klassenbibliothek

**Einführung: Java 9.**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- orTimeout beendet ein nicht abgeschlossenes CompletableFuture nach einer Frist außergewöhnlich.
- completeOnTimeout liefert stattdessen einen Ersatzwert; beide Methoden verändern das ursprüngliche Future.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

