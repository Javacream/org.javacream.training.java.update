package org.javacream.training.java11.flow_api_reactive_streams;

/** Minimales Beispiel: Flow API (Reactive Streams). */
public class Demo {
    public static void main(String[] args) throws Exception {
        var publisher = new java.util.concurrent.SubmissionPublisher<String>();
        System.out.println("Publisher: " + publisher.getClass().getSimpleName()); publisher.close();
    }
}
