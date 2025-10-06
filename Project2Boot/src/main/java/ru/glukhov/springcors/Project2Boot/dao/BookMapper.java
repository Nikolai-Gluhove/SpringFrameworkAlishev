package ru.glukhov.springcors.Project2Boot.dao;//package project1Library.dao;
//
//import org.springframework.jdbc.core.RowMapper;
//import project1Library.models.Book;
//
//import java.sql.ResultSet;
//import java.sql.SQLException;
//
//public class BookMapper implements RowMapper<Book> {
//    @Override
//    public Book mapRow(ResultSet rs, int rowNum) throws SQLException {
//        Book book = new Book();
//
//        book.setId(rs.getInt("id"));
//        book.setAuthor(rs.getString("author"));
//        book.setPersonId(rs.getInt("person_id"));
//        book.setTitle(rs.getString("title"));
//        book.setYearOfWriting(rs.getInt("year_of_writing"));
//
//        return book;
//    }
//}
