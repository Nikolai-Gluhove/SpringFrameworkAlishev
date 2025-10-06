package ru.glukhov.springcors.Project2Boot.dao;//package project1Library.dao;
//
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Component;
//import project1Library.models.Book;
//
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Component
//public class BookDAO {
//
//    private final JdbcTemplate jdbcTemplate;
//
//    @Autowired
//    public BookDAO(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }
//
//    private List<Book> booksList;
//    private int countId = 0;
//
//    {
//        booksList = new ArrayList<>();
//        booksList.add(new Book(++countId, 1, "Имя книги 1", "Имя автора 1", 2001));
//        booksList.add(new Book(++countId, 2, "Имя книги 2", "Имя автора 2", 2002));
//        booksList.add(new Book(++countId, "Имя книги 3", "Имя автора 3", 2003));
//        booksList.add(new Book(++countId, "Имя книги 4", "Имя автора 4", 2004));
//        booksList.add(new Book(++countId, "Имя книги 5", "Имя автора 5", 2005));
//    }
//
//
//    //перечень всех книг
//    public List<Book> index(){
//        return jdbcTemplate.query("SELECT * FROM book;", new BookMapper());
//    }
//
//    //добавить книгу
//    public void save(@Valid Book book) {
//        jdbcTemplate.update("INSERT INTO book(author, title, year_of_writing) VALUES(?, ?, ?);",
//                book.getAuthor(),
//                book.getTitle(),
//                book.getYearOfWriting());
//    }
//
//    //одна конкретная книга
//    public Book show(int id) {
//        return jdbcTemplate.query("SELECT * FROM book WHERE id=?;", new Object[]{id}, new BookMapper())
//                .stream().findAny().orElse(null);
//    }
//
//    //изменить книгу
//    public void update(int id, Book bookNewValue) {
//        jdbcTemplate.update("UPDATE book SET author=?, title=?, year_of_writing=? WHERE id =?;",
//                bookNewValue.getAuthor(),
//                bookNewValue.getTitle(),
//                bookNewValue.getYearOfWriting(),
//                id);
//    }
//
//
//    //указать владельца книги
//    public void addHolder(int idBook ,int idPerson){
//        jdbcTemplate.update("UPDATE book SET person_id=? WHERE id=?;", idPerson, idBook);
//    }
//
//    //снять кнгу с владельца
//    public void deleteHolder(int idBook){
//        jdbcTemplate.update("UPDATE book SET person_id=NULL WHERE id=?", idBook);
//    }
//
//    //удалить книгу
//    public void delete(int id){
//        jdbcTemplate.update("DELETE FROM book WHERE id=?", id);
//    }
//}
