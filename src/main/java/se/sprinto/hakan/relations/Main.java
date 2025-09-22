package se.sprinto.hakan.relations;

import se.sprinto.hakan.relations.model.Address;
import se.sprinto.hakan.relations.model.Child;
import se.sprinto.hakan.relations.model.Person;

import java.util.ArrayList;
import java.util.List;

public class Main {


    public static void main(String[] args) {
        Child child1 = new Child("Kalle");
        Child child2 = new Child("Pelle");

        List<Child> children = new ArrayList<>();
        children.add(child1);
        children.add(child2);

        Address address = new Address("Gatan 13", 14530);
        //address.getStreet();
        Person person = new Person("Håkan Gleissman", 54, address);

        person.setChildren(children);


        System.out.println(person.getAddress().getStreet());
    }
}
