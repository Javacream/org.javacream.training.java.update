package org.javacream.interfaces.service;

public class AddressApplication {
    public static void main(String[] args) {
        AddressService addressService = new AddressService() {};
        Address a1 = new Address("München", "Marienplatz");
        Address a2 = new Address("M", "Marienplatz");
        System.out.println(addressService.normalize(a1));
        System.out.println(addressService.check(a1));
        System.out.println(addressService.check(a2));
    }
}
