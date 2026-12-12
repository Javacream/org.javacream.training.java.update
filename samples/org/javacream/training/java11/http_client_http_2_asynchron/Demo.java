package org.javacream.training.java11.http_client_http_2_asynchron;

/** Minimales Beispiel: HTTP Client (HTTP/2, asynchron). */
public class Demo {
    public static void main(String[] args) throws Exception {
        var client = java.net.http.HttpClient.newHttpClient();
        var request = java.net.http.HttpRequest.newBuilder(java.net.URI.create("https://example.org")).GET().build();
        System.out.println(request.uri()); // Kein Netzwerkzugriff erforderlich
    }
}
