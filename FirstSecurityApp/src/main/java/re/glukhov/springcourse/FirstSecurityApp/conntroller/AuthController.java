package re.glukhov.springcourse.FirstSecurityApp.conntroller;


import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import re.glukhov.springcourse.FirstSecurityApp.moduls.Person;
import re.glukhov.springcourse.FirstSecurityApp.services.RegistrationService;
import re.glukhov.springcourse.FirstSecurityApp.util.PeronValidator;

//возвращает представление где именно находиться форма логирования
@Controller
@RequestMapping("/auth")
public class AuthController {

    private final PeronValidator peronValidator;
    private final RegistrationService registrationService;

    @Autowired
    public AuthController(PeronValidator peronValidator, RegistrationService registrationService) {
        this.peronValidator = peronValidator;
        this.registrationService = registrationService;
    }

    @GetMapping("/login")
    public String loginPage(){
        return "auth/login";
    }

    @GetMapping("/registration")
    public String registrationPage(@ModelAttribute("person") Person person){
        return "auth/registration";
    }

    @PostMapping("/registration")
    public String performRegistration(@ModelAttribute("person") @Valid Person person,
                                      BindingResult bindingResult){
        peronValidator.validate(person, bindingResult);

        if (bindingResult.hasErrors()){
            return "/auth/registration";
        }

        registrationService.register(person);

        return "redirect:/auth/login";
    }
}
