# Post-Quantum Cryptography: ML-KEM und ML-DSA

**Kategorie:** Relevante Erweiterungen der Klassenbibliothek

**Einführung: Java 24; [JEP 496](https://openjdk.org/jeps/496); [JEP 497](https://openjdk.org/jeps/497).**

Dieses Feature wird hier als eigenständiger Baustein für die Java-LTS-Schulung behandelt. Es wurde gegenüber der vorherigen LTS-Version neu verfügbar beziehungsweise wesentlich erweitert.

## Wesentliche Neuerungen

- ML-KEM dient der quantenresistenten Schlüsselkapselung, ML-DSA digitalen Signaturen.
- Die Algorithmen sind über JCA/JCE-Provider verfügbar; die konkrete Konfiguration ist entscheidend.

## Demo

`Demo.java` zeigt eine kompakte Verwendung der API bzw. Syntax.

