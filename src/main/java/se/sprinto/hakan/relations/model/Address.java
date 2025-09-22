package se.sprinto.hakan.relations.model;

public class Address {
    private String street;
    private int postalCode;

    public Address(String street, int postalCode) {
        this.street = street;
        this.postalCode = postalCode;
    }

    public String getStreet() {
        return street;
    }

    public int getPostalCode() {
        return postalCode;
    }
}
