package org.javacream.training.java11.files_readstring_und_writestring;

/** Minimales Beispiel: Files.readString und writeString. */
public class Demo {
    public static void main(String[] args) throws Exception {
        var p = java.nio.file.Files.createTempFile("demo", ".txt");
        try { java.nio.file.Files.writeString(p, "Hallo"); System.out.println(java.nio.file.Files.readString(p)); } finally { java.nio.file.Files.deleteIfExists(p); }
    }
}
