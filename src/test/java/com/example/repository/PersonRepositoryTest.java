package com.example.repository;
import org.junit.jupiter.api.*;

import com.example.entity.AadharCard;
import com.example.entity.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataJpaTest
public class PersonRepositoryTest {
    @Autowired
    private PersonRepo personRepo;
    @Autowired
    private AadharRepo adharRepo;

    @Test
    void savePersonTest()
    {
        AadharCard card=new AadharCard("638492992268","Kolkata");
        Person person=new Person("Rivu",36,card);
        personRepo.save(person);

        Optional<Person> personFound=personRepo.findByName("Rivu");
        assertThat(personFound).isPresent();
        assertThat(personFound.get().getName()).isEqualTo("Rishin");

    }

    @Test
    void saveAadharNumberTest()
    {
        AadharCard card=new AadharCard("638492992268","Kolkata");
        Person person=new Person("Rishin",36,card);
        personRepo.save(person);

        Optional<Person> found=personRepo.findByAadharNumber("638492992268");
        assertThat(found).isPresent();
        assertThat(found.get().getCard().getAadharNumber()).isEqualTo("638492992268");
    }

    @Test
    void testSaveAndFindPersonBidirectional() {
        Person person = new Person(null, "Ravi", 25, null);
        AadharCard aadhar = new AadharCard(null, "123456789012", "Delhi", person);
        person.setCard(aadhar);
        personRepo.save(person);

        Optional<AadharCard> found = adharRepo.findByPersonName("Ravi");
        assertThat(found).isPresent();
        assertThat(found.get().getPerson().getName()).isEqualTo("Ravi");
    }
}
