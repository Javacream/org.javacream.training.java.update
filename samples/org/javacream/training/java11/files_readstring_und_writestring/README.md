# Files.readString und writeString

**Kategorie:** Relevante Erweiterungen der Klassenbibliothek

**Einführung: Java 11.**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- Files.readString und Files.writeString lesen beziehungsweise schreiben Text ohne manuelle Stream-Verwaltung.
- Ohne Charset-Argument verwenden sie UTF-8; große Dateien sollten weiterhin gestreamt werden.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

