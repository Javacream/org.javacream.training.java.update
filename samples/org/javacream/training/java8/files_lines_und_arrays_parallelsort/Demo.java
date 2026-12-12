package org.javacream.training.java8.files_lines_und_arrays_parallelsort;

/** Minimales Beispiel: Files.lines und Arrays.parallelSort. */
public class Demo {
    public static void main(String[] args) throws Exception {
        java.nio.file.Path path = java.nio.file.Files.createTempFile("java-demo", ".txt");
        try { java.nio.file.Files.write(path, "eins\nzwei\n".getBytes(java.nio.charset.StandardCharsets.UTF_8)); try (java.util.stream.Stream<String> lines = java.nio.file.Files.lines(path)) { lines.forEach(System.out::println); } } finally { java.nio.file.Files.deleteIfExists(path); }
    }
}
