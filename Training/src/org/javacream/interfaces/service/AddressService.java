package org.javacream.interfaces.service;

public interface AddressService {
    default Address normalize(Address a){
        return new Address(a.getCity().toUpperCase(), a.getStreet().toUpperCase());
    }
    default boolean check(Address a){
        return check_length(a.getCity()) && check_length(a.getStreet());
    }

    private boolean check_length(String s){
        return s.length() >= 2;
    }
}
