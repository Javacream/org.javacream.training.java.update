package org.javacream.npe;

public class Demo {
    public static void main(String[] args) {
        var d = new Demo();
        d.doSomething(null);
    }

    public void doSomething(String foo){
        var goo = "egal";
        System.out.println(foo.length() + goo.length());
    }
}
