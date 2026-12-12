package org.javacream.instance_of;

public class Demo {
    void doSomething(Object o){
        // Java 8
        if (o instanceof Integer){
            Integer i = (Integer)o;
            System.out.println("Die Zahl war " + i);
        }
        //Java 11
        if (o instanceof String s){
            System.out.println("Die Zeichenkette war " + s);
        }

    }

    public static void main(String[] args) {
        var d = new Demo();
        d.doSomething("Hugo");
        d.doSomething(42);
    }
}
