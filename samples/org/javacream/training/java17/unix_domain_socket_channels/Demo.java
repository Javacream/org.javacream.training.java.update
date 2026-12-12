package org.javacream.training.java17.unix_domain_socket_channels;

/** Minimales Beispiel: Unix-Domain Socket Channels. */
public class Demo {
    public static void main(String[] args) throws Exception {
        System.out.println(java.net.UnixDomainSocketAddress.of("/tmp/java-demo.sock"));
    }
}
