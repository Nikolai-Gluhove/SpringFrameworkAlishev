package re.glukhov.springcourse.FirstSecurityApp.conntroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import re.glukhov.springcourse.FirstSecurityApp.security.PersonDetails;
import re.glukhov.springcourse.FirstSecurityApp.services.AdminService;

@Controller
public class HelloController {
    private final AdminService adminService;

    @Autowired
    public HelloController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/hello")
    public String sayHello(){
       return "hello";
    }


    @GetMapping("/showUserInfo")
    public String showUserInfo(){
        //получение объекта аутентификации
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        //получение доступа к personDetails
        PersonDetails personDetails = (PersonDetails) authentication.getPrincipal();

        System.out.println(personDetails.getPerson());

        return "hello";
    }

    @GetMapping("/admin")
    public String adminPage(){
        adminService.doAdminStuff();
        return "admin";
    }
}
