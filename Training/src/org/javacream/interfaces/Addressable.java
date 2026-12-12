package org.javacream.interfaces;

import java.util.List;

public interface Addressable {
    String getAddress();
    default String getNormalizedAddress(){
        String address = getAddress();
        return address.toUpperCase();
    }
    default boolean validateAddress(){
        String address = getAddress();
        var splitted = split(address);
        return checkCityLength(splitted[0]) && checkStreetLength(splitted[1]) ;
    }

    private String[] split(String address){
        return address.split(",", -1);
    }
    private boolean checkCityLength(String city){
        return city.length() >= 2;}

    private boolean checkStreetLength(String street){
        return street.length() >= 3;
    }
}

