package ru.glukhov.springcors.Project2Boot.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.glukhov.springcors.Project2Boot.models.Person;
import ru.glukhov.springcors.Project2Boot.services.PeopleService;
import ru.glukhov.springcors.Project2Boot.util.PersonValidator;


@Controller
@RequestMapping("/people")
public class PersonController {

    private final PeopleService peopleService;
    private final PersonValidator personValidator;

    @Autowired
    public PersonController(PeopleService peopleService , PersonValidator personValidator) {
        this.peopleService = peopleService;
        this.personValidator = personValidator;
    }

    //форма всех людей
    @GetMapping
    public String index(Model model){
        model.addAttribute("people", peopleService.findAll());
        return "person/peoples";
    }

    //форма создания человека
    @GetMapping("/new")
    public String addPerson(@ModelAttribute("person") Person person){
        return "person/addPeople";
    }

    //создание человека
    @PostMapping()
    public String createPerson(@ModelAttribute("person") @Valid Person person,
                               BindingResult bindingResult){

        personValidator.validate(person, bindingResult);

        if (bindingResult.hasErrors()){
            return "person/addPeople";
        }

        peopleService.save(person);
        return "redirect:/people";
    }

    //форма человека
    @GetMapping("/{id}")
    public String person(@PathVariable("id") int id,
                         Model model){
        Person person = peopleService.findOne(id);

       model.addAttribute("person", person);

        return "person/people";
    }

    //форма изменения человека
    @GetMapping("/{id}/edit")
    public String editPerson(@PathVariable("id") int id,
                             Model model){
        model.addAttribute("person", peopleService.findOne(id));
        return "person/editPeople";
    }

    //изменение человека
    @PatchMapping("/{id}")
    public String personUpdate(@PathVariable("id") int id,
                               @ModelAttribute("person") @Valid Person person,
                               BindingResult bindingResult){

        personValidator.validate(person, bindingResult);

        if(bindingResult.hasErrors()){
            return "person/editPeople";
        }

        peopleService.update(id, person);
        return "redirect:/people";
    }

    //удаление человека
    @DeleteMapping("/{id}")
    public String deletePerson(@PathVariable("id") int id){
        peopleService.delete(id);
        return "redirect:/people";
    }
}
