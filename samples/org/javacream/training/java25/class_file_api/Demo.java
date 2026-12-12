package org.javacream.training.java25.class_file_api;

/** Minimales Beispiel: Class-File API. */
public class Demo {
    public static void main(String[] args) throws Exception {
        var model = java.lang.classfile.ClassFile.of().parse(java.nio.file.Path.of(Demo.class.getResource("Demo.class").toURI()));
        System.out.println(model.thisClass().asInternalName());
    }
}
