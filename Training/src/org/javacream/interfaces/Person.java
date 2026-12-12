package org.javacream.interfaces;

public class Person implements Addressable{
    private String address;
    public Person(String address){
        this.address = address;
    }


    @Override
    public String getAddress() {
        return this.address;
    }


}
