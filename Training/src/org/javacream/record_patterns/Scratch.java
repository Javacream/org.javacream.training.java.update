package org.javacream.record_patterns;

public class Scratch {
    public static void main(String[] args) {
        var s = new Scratch();
        var point = new Point(10, 20);
        beforeJava21(point);
        afterJava21(point);
    }

    private static void beforeJava21(Object o) {
        if (o instanceof Point p){
            var sum = p.x() + p.y();
            System.out.println(sum);
        }
    }
    private static void afterJava21(Object o) {
        if (o instanceof Point(Integer x, Integer y)){
            var sum = x + y;
            System.out.println(sum);
        }
    }
}

record Point(Integer x, Integer y){}
