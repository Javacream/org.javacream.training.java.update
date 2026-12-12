package org.javacream.text;

public class Demo {
    public static void main(String[] args) {
        var oneliner = "<h1>Header</h1><ul><li>Element</li><li>Element</li></ul>";
        var multiline_java8 = "<h1>"
        + "... ";

        var multiline_java17 = """
                <h1>Header</h1>
                <ul>
                    <li>%s</li>
                    <li>%s</li>
                </ul>
                """;
        System.out.println(multiline_java17.formatted("Element1", "Element2"));

        //String interpolation
        var e1 = "Element1";
        var e2 = "Element1";
        //var multiline_java21 = STR."Element 1 is \{e1} and Element 2 = \{e2}";
        //System.out.println(multiline_java21);
    }
}
