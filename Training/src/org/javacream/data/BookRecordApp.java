package org.javacream.data;

public class BookRecordApp {
    public static void main(String[] args) {
        var book1 = new BookRecord("ISBN1", "Title1", 19.99, 300);
        var book2 = new BookRecord("ISBN1", "Title1", 19.99, 300);
        var book3 = new BookRecord("ISBN2", "Title1", 19.99, 300);
        System.out.println(book1.title());
        System.out.println(book1);
        System.out.println(book1 == book2);
        System.out.println(book1.equals(book2));
        System.out.println(book1.equals(book3));
        book1.doSomething();



    }
}
