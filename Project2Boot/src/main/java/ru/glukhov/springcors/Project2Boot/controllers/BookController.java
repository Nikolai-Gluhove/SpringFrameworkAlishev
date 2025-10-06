package ru.glukhov.springcors.Project2Boot.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.glukhov.springcors.Project2Boot.models.Book;
import ru.glukhov.springcors.Project2Boot.models.Person;
import ru.glukhov.springcors.Project2Boot.services.BooksService;
import ru.glukhov.springcors.Project2Boot.services.PeopleService;


@Controller
@RequestMapping("/books")
public class BookController {

    private final BooksService booksService;
    private final PeopleService peopleService;

    @Autowired
    public BookController(BooksService booksService, PeopleService peopleService) {
        this.booksService = booksService;
        this.peopleService = peopleService;
    }

    //все книги
    @GetMapping
    public String index(@RequestParam(value = "page", required = false) Integer page,
                        @RequestParam(value = "books_per_page", required = false) Integer booksPerPage,
                        @RequestParam(value = "sort_by_year", required = false) boolean sortByYear,
                        Model model){

        model.addAttribute("booksList", booksService.findAll(page, booksPerPage, sortByYear));

        return "/book/books";
    }

    //одна книгна
    @GetMapping("/{id}")
    public String book(@PathVariable("id") int id,
                       Model model){


        Book book = booksService.findOne(id);
        model.addAttribute("book", book);

        //Добавить людей в модель (через сервис)
        if (book.getOwner() == null){
            model.addAttribute("people", peopleService.findAll());
            model.addAttribute("person", new Person());
        } else {
            model.addAttribute("person", book.getOwner());
        }

        return "/book/book";
    }

    //страница создания книги
    @GetMapping("/new")
    public String addBook(Model model, Book book){
        return "/book/addBook";
    }

    //создание книги
    @PostMapping()
    public String createBook(@ModelAttribute("book") @Valid Book book, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            return "/book/addBook";
        }

        booksService.save(book);
        return "redirect:/books";
    }

    //страница изменения книги
    @GetMapping("/{id}/edit")
    public String editBook(@PathVariable("id") int id,
                           Model model){
        model.addAttribute("book", booksService.findOne(id));
        return "/book/editBook";
    }

    //изменение книги
    @PatchMapping("/{id}")
    public String bookUpdate(@PathVariable("id") int id,
                             @ModelAttribute("book") @Valid Book book, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            return "/book/editBook";
        }

        booksService.update(id, book);
        return "redirect:/books";
    }

    //удаление книги
    @DeleteMapping("/{id}")
    public String bookDelete(@PathVariable("id") int id){
        booksService.delete(id);
        return "redirect:/books";
    }


    //добавить книги владельца
    @PatchMapping("/holder/{id}")
    public String addHolder(@PathVariable("id") int id,
                            @ModelAttribute("person") Person person){
        booksService.addOwner(id, person);
        return "redirect:/books";
    }

    //освободить книгу от владельца
    @PatchMapping("/deleteHolder")
    public String deleteHolder(@ModelAttribute("book") Book book){
        booksService.deleteOwner(book);
        return "redirect:/books";
    }


    //страница поиска книги
    @GetMapping("/search")
    public String searchBooks(@RequestParam(value = "name", required = false) String name,
                              Model model){
        model.addAttribute("name", name);

        if (name != null){
            model.addAttribute("bookList", booksService.findByNameStartingWithIgnoreCase(name));
        }else {
            model.addAttribute("bookList", null);
        }

        return "/book/searchBooks";
    }
}
