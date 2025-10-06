package ru.glukhov.springcors.Project2Boot.dao;//package project1Library.dao;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Component;
//import project1Library.models.Book;
//import project1Library.models.Person;
//
//import java.util.List;
//import java.util.Optional;
//
//@Component
//public class PersonDAO {
//
//   private final JdbcTemplate jdbcTemplate;
//
//   @Autowired
//    public PersonDAO(JdbcTemplate jdbcTemplate) {
//        this.jdbcTemplate = jdbcTemplate;
//    }
//
//    public List<Person> index(){
//        return jdbcTemplate.query("SELECT * FROM person;", new PersonMapper());
//    }
//
//    public Person show(int id){
//        return jdbcTemplate.query("SELECT * FROM person WHERE id=?;",
//                        new Object[]{id}, new PersonMapper())
//                .stream().findAny().orElse(null);
//    }
//
//    public Optional<Person> show(String name){
//       return jdbcTemplate.query("SELECT * FROM person WHERE name=?;",
//               new Object[]{name}, new PersonMapper())
//               .stream().findAny();
//    }
//
//    public void save(Person person) {
//        jdbcTemplate.update("INSERT INTO person(name, year_of_birth) VALUES(?, ?);",
//                person.getName(),
//                person.getYearOfBirth());
//    }
//
//    public void delete(int id) {
//        jdbcTemplate.update("DELETE FROM person WHERE id=?;", id);
//    }
//
//    public void update(int id, Person personNewValue) {
//        jdbcTemplate.update("UPDATE person SET name=?, year_of_birth=? WHERE id=?;",
//                personNewValue.getName(),
//                personNewValue.getYearOfBirth(),
//                id);
//    }
//
//
//    public List<Book> getBooksByPersonId(int idPerson){
//        List<Book> bookList = jdbcTemplate.query("SELECT * FROM book WHERE person_id=?", new Object[]{idPerson}, new BookMapper());
//
//        if (bookList.isEmpty()){
//            return null;
//        } else {
//            return bookList;
//        }
//    }
//}
