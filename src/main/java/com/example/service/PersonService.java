package com.example.service;

import com.example.entity.Person;

import java.util.List;

public interface PersonService {
    public Person createPerson(Person person);
    public List<Person> getAllPersons();
    public Person getPersonById(long id);
    public Person updatePerson(Long id,Person person);
    public void deletePersonById(long id);
}
