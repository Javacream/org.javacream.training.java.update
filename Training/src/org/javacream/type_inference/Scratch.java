package org.javacream.type_inference;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.function.Consumer;
import java.util.function.Function;

public class Scratch {
	
    void introduceVar(){
        var sb = new StringBuffer("Hugo");
    }

    void playWithVar(){
        var sb = new StringBuffer("Hugo");
        Object untyped = new StringBuffer("Hugo");
        sb = new StringBuffer("Emil");
        //sb = "Fritz";
        untyped = new StringBuffer("Emil");
        untyped = "Fritz";
    }
    //invalidUsageOfVar
    //void methodWithParam(var p1){}
    //methodWithParam("s");
    //var sb;
    //sb = new StringBuffer("");
//    class Demo{
//        var attr;
//        public Demo(){
//            attr = StringBuffer("");
//        }
//    }

//    public var do_something(){
//        return 42;
//    }
    public void demoVarWithLambdas(){
        Function<String, Integer> fromStringToInt = new Function<String, Integer>() {
            @Override
            public Integer apply(String string) {
                return string.length();
            }
        };
        Function<String, Integer> fromStringToIntWithLambda = s -> s.length();
        var fromStringToIntWithVar = new Function<String, Integer>() {
            @Override
            public Integer apply(String string) {
                return string.length();
            }
        };
        //var works_not = s -> s.length();
        //var works_not = (String s) -> {return s.length();};
        interface Demo{
            Integer foo(String p);
        }
        Demo d = (String s) -> {return s.length();};
        Function<String, Integer> f = (String s) -> {return s.length();};
        Function<String, Integer> fromStringToIntWithLambdaAndType = (String s) -> s.length();
        Function<String, Integer> fromStringToIntWithLambdaAndVar = (var s) -> s.length();//Geht nicht in Java8

        //Function<String, Integer> fromStringToIntWithLambdaAndAnnotation = @DemoAnnotation s -> s.length();
        Function<String, Integer> fromStringToIntWithLambdaAndTypeAndAnnotation = (@DemoAnnotation String s) -> s.length();
        Function<String, Integer> fromStringToIntWithLambdaAndVarAndAnnotation = (@DemoAnnotation var s) -> s.length();//Geht nicht in Java8

        Consumer<Object> x = System.out::print;
        Function<Integer, String> y = this::demoMethod;
        // var y2 = this::demoMethod; //demoVar hat eine Signatur, keinen fixen Typ (!)
    }
    String demoMethod(Integer i){
        return "Number " + i;
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.PARAMETER)
    @interface DemoAnnotation{}
}
