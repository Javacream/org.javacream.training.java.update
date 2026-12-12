package org.javacream.data;

public class BookApplication {
    public static void main(String[] args) {
        var book1 = new Book("ISBN1", "Title1", 19.99, 200);
        var book2 = new Book("ISBN2", "Title2", 19.99, 200);
        var book3 = new Book("ISBN1", "Title1", 19.99, 200);

        System.out.println(book1);
        System.out.println(book1 == book2);
        System.out.println(book1 == book3);
        System.out.println(book1.equals(book2));
        System.out.println(book1.equals(book3));

        System.out.println(book1.isbn());




    }
}
