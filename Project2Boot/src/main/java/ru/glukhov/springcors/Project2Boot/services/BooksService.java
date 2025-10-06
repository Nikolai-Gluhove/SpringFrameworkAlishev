package ru.glukhov.springcors.Project2Boot.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.glukhov.springcors.Project2Boot.models.Book;
import ru.glukhov.springcors.Project2Boot.models.Person;
import ru.glukhov.springcors.Project2Boot.repositories.BooksRepository;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class BooksService {

    private final BooksRepository booksRepository;

    @Autowired
    public BooksService(BooksRepository booksRepository) {
        this.booksRepository = booksRepository;
    }

    public Book findOne(int id){
        Optional<Book> foundBook = booksRepository.findById(id);
        return foundBook.orElse(null);
    }

    public List<Book> findAll(Integer page,
                              Integer booksPerPage,
                              boolean sortByYear){

        if (page != null && booksPerPage != null && sortByYear){
            return booksRepository.findAll(PageRequest.of(page, booksPerPage, Sort.by("yearOfWriting"))).getContent();
        } else if (page != null && booksPerPage != null) {
            return  booksRepository.findAll(PageRequest.of(page, booksPerPage)).getContent();
        } else if (sortByYear) {
            return booksRepository.findAll(Sort.by("yearOfWriting"));
        } else {
            return booksRepository.findAll();
        }
    }

    @Transactional
    public void save(Book book){
        booksRepository.save(book);
    }

    @Transactional
    public void update(int id, Book updateBook){
        Book bookToBeUpdated = booksRepository.findById(id).get();

        updateBook.setId(id);
        updateBook.setOwner(bookToBeUpdated.getOwner());

        booksRepository.save(updateBook);
    }

    @Transactional
    public void delete(int id){
        booksRepository.deleteById(id);
    }

    @Transactional
    public void addOwner(int id, Person person){
        Book bookAddOwner = booksRepository.getReferenceById(id);
        bookAddOwner.setOwner(person);
        bookAddOwner.setTookDate(LocalDateTime.now());
    }

    @Transactional
    public void deleteOwner(Book book){
        Book deleteOwnerBook = booksRepository.getReferenceById(book.getId());
        deleteOwnerBook.setOwner(null);
        deleteOwnerBook.setTookDate(null);
    }

    public List<Book> findByNameStartingWithIgnoreCase(String name){
        return booksRepository.findByTitleStartingWithIgnoreCase(name);
    }
}
