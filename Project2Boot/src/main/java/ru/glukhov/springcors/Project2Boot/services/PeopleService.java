package ru.glukhov.springcors.Project2Boot.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.glukhov.springcors.Project2Boot.models.Book;
import ru.glukhov.springcors.Project2Boot.models.Person;
import ru.glukhov.springcors.Project2Boot.repositories.PeopleRepository;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class PeopleService {

    private final PeopleRepository peopleRepository;

    @Autowired
    public PeopleService(PeopleRepository peopleRepository) {
        this.peopleRepository = peopleRepository;
    }

    public List<Person> findAll(){
        return peopleRepository.findAll();
    }

    public Person findOne(int id){
        Optional<Person> foundPerson = peopleRepository.findByIdWithBooks(id);

        if (foundPerson != null){
            LocalDateTime dateNow = LocalDateTime.now();
            for(Book book :foundPerson.get().getBooks()){
                if (ChronoUnit.DAYS.between(book.getTookDate(), dateNow) > 10){
                    book.setExpired(true);
                }
            }
        }

        return foundPerson.orElse(null);
    }

    @Transactional
    public void save(Person person){
        peopleRepository.save(person);
    }

    @Transactional
    public void update(int id, Person updatePerson){
        updatePerson.setId(id);
        peopleRepository.save(updatePerson);
    }

    @Transactional
    public void delete(int id){
        peopleRepository.deleteById(id);
    }


    public Person findByName(String name){
        Optional<Person> person = peopleRepository.findByName(name);
        return person.orElse(null);
    }
}
