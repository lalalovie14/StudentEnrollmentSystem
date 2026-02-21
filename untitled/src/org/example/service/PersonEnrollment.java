package org.example.service;

import org.example.model.Person;

import java.util.ArrayList;

public class PersonEnrollment   {
    private ArrayList<Person> personLists = new ArrayList<>();

    public void addPerson(Person person){
        personLists.add(person);
    }

    public void displayAll(){

    }
}
