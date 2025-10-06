package re.glukhov.springcourse.FirstSecurityApp.conntroller;


import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import re.glukhov.springcourse.FirstSecurityApp.DTO.PersonDTO;
import re.glukhov.springcourse.FirstSecurityApp.moduls.AuthenticationDTO;
import re.glukhov.springcourse.FirstSecurityApp.moduls.Person;
import re.glukhov.springcourse.FirstSecurityApp.security.JWTUtil;
import re.glukhov.springcourse.FirstSecurityApp.services.RegistrationService;
import re.glukhov.springcourse.FirstSecurityApp.util.PeronValidator;

import java.util.Map;


//возвращает представление где именно находиться форма логирования
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final PeronValidator peronValidator;
    private final RegistrationService registrationService;
    private final JWTUtil jwtUtil;
    private final ModelMapper modelMapper;
    private final AuthenticationManager authenticationManager;

    @Autowired
    public AuthController(PeronValidator peronValidator, RegistrationService registrationService, JWTUtil jwtUtil, ModelMapper modelMapper, AuthenticationManager authenticationManager) {
        this.peronValidator = peronValidator;
        this.registrationService = registrationService;
        this.jwtUtil = jwtUtil;
        this.modelMapper = modelMapper;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/registration")
    public Map<String, String> performRegistration(@RequestBody @Valid PersonDTO personDTO,
                                      BindingResult bindingResult){
        Person person = convertToPerson(personDTO);

        peronValidator.validate(person, bindingResult);

        if (bindingResult.hasErrors()){
            return Map.of("message", "Ошибка!");
        }

        registrationService.register(person);

        String token = jwtUtil.generateToken(person.getUsername());
        return Map.of("jwt-token", token);
    }

    @PostMapping("/login")
    public Map<String, String> performLogin(@RequestBody AuthenticationDTO authenticationDTO){
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(authenticationDTO.getUsername(), authenticationDTO.getPassword());

        try {
            authenticationManager.authenticate(authenticationToken);
        } catch (BadCredentialsException e){
            return Map.of("message", "Incorrect credentials");
        }

        String token = jwtUtil.generateToken(authenticationDTO.getUsername());
        return Map.of("jwt-token", token);
    }

    private Person convertToPerson(PersonDTO personDTO){
        return  this.modelMapper.map(personDTO, Person.class);
    }
}
