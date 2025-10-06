package ru.glukhov.springcors.Project2Boot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.glukhov.springcors.Project2Boot.models.Person;

import java.util.Optional;

public interface PeopleRepository extends JpaRepository<Person, Integer> {

    @Query("SELECT p FROM Person p LEFT JOIN FETCH p.books WHERE p.id = :id")
    Optional<Person> findByIdWithBooks(@Param("id") int id);


    Optional<Person> findByName(String name);
}
