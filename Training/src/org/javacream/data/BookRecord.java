package org.javacream.data;


public record BookRecord(String isbn, String title, Double price, Integer pages) {
    static String demo = "Hugo";
    public void doSomething(){
        System.out.println("calling doSomething " + this.title);
    }

    public void price(Double newPrice){
        //this.price = newPrice;
    }

    @Override
    public String toString(){
        return "Hugo";
    }
}

