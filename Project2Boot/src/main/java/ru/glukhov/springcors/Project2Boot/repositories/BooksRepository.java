package ru.glukhov.springcors.Project2Boot.repositories;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.glukhov.springcors.Project2Boot.models.Book;

import java.util.List;

public interface BooksRepository extends JpaRepository<Book, Integer> {

    @EntityGraph(
            type = EntityGraph.EntityGraphType.FETCH,
            attributePaths = "owner.name")
    public List<Book> findByTitleStartingWithIgnoreCase(String name);
}
