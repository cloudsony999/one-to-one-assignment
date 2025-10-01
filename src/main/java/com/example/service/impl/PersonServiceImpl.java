package com.example.service.impl;

import com.example.entity.Person;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.PersonRepo;
import com.example.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonServiceImpl implements PersonService {

    @Autowired
    private PersonRepo personRepo;

    @Override
    public Person createPerson(Person person) {
        if(person.getCard()!=null){
            person.getCard().setPerson(person);
        }
       return personRepo.save(person);
    }

    @Override
    public List<Person> getAllPersons() {
        return personRepo.findAll();
    }

    @Override
    public Person getPersonById(long id) {
       return personRepo.findById(id)
               .orElseThrow(()->new ResourceNotFoundException("Person","id",id));
    }

    @Override
    public Person updatePerson(Long id, Person person) {
        if (personRepo.existsById(id)) {
            Person p = personRepo.findById(id).get();
            p.setName(person.getName());
            p.setAge(person.getAge());
            p.getCard().setAadharNumber(person.getCard().getAadharNumber());
            p.getCard().setAddress(person.getCard().getAddress());
            if(person.getCard()!=null){
                person.getCard().setPerson(p);
                p.setCard(person.getCard());
            }
            return personRepo.save(p);
        } else {
            throw new ResourceNotFoundException("Person", "id", id);
        }
    }

    @Override
    public void deletePersonById(long id) {
        if (personRepo.existsById(id)) {
            personRepo.deleteById(id);
        } else {
            throw new ResourceNotFoundException("Person", "id", id);
        }
    }
}
