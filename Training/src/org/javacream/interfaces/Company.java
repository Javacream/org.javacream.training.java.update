package org.javacream.interfaces;

public class Company implements Addressable{
    private String address;
    public Company(String address){
        this.address = address;
    }


    @Override
    public String getAddress() {
        return this.address;
    }

}
