package re.glukhov.springcourse.FirstSecurityApp.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import re.glukhov.springcourse.FirstSecurityApp.moduls.Person;
import re.glukhov.springcourse.FirstSecurityApp.services.PeopleService;

import java.util.Optional;

@Component
public class PeronValidator implements Validator {

    private final PeopleService peopleService;

    @Autowired
    public PeronValidator(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return Person.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Person person = (Person) target;

        Optional<Person> findPerson = peopleService.findByUsername(person.getUsername());

        if (findPerson.isEmpty()){
            return; // все ок, пользователь не найден
        }else {
            errors.rejectValue("username", "", "Человек с таким именем пользователя уже существует.");
        }
    }
}
