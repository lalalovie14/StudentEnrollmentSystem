package org.example.model;

import org.example.service.PersonEnrollment;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        PersonEnrollment personEnrollment = new PersonEnrollment();

        personEnrollment.addPerson(new Person("Alice", 45));

        // CRUD Operations
        // C - Create, R - Read, U - Update, D - Delete

        Person p1 = new Person("Alice", 67);
        Person p2 = new Person("Bob", 78);
        Person p3 = new Person("Charlie", 60);

        // CREATE
        personLists.add(p1);
        personLists.add(p2);
        personLists.add(p3);
        personLists.add(new Person("David",90));

        // OUTPUT
        System.out.println(personLists);

        for(Person p: personLists){
            System.out.println(p.getName());
            System.out.println(p.getAge());
        }
        // READ
        System.out.println("Original List:");
        System.out.println(personLists);

        // UPDATE
        personLists.get(1).setName("Bob the Builder");
        personLists.get(0).setAge(47);

        System.out.println("\nAfter Update:");
        System.out.println(personLists);

        // DELETE
        personLists.remove(2);

        System.out.println("\nAfter Delete:");
        System.out.println(personLists);
    }
}