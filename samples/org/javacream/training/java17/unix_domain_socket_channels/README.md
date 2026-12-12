# Unix-Domain Socket Channels

**Kategorie:** Relevante Erweiterungen der Klassenbibliothek

**Einführung: Java 16; [JEP 380](https://openjdk.org/jeps/380).**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- Unix-Domain-Sockets ermöglichen lokale IPC über SocketChannel und ServerSocketChannel.
- Sie verwenden Dateisystempfade statt IP-Adressen und sind plattformabhängig.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

