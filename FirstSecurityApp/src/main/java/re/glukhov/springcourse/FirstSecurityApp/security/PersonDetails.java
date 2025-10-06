package re.glukhov.springcourse.FirstSecurityApp.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import re.glukhov.springcourse.FirstSecurityApp.moduls.Person;

import java.util.Collection;
import java.util.Collections;

public class PersonDetails implements UserDetails {
    private final Person person;

    public PersonDetails(Person person) {
        this.person = person;
    }

    //получает роли из бд и возвращает права которые есть у пользователя
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority(person.getRole()));
    }

    //возвращает пароль сущности
    @Override
    public String getPassword() {
        return this.person.getPassword();
    }

    //возвращает имя сущности
    @Override
    public String getUsername() {
        return this.person.getUsername();
    }

    //указывает что текущаий акаунт не просрочена
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    //указыват что текущий акаунт не заблокирован
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    //указывает что пароль от текущего акаунта не просрочен
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    //указывает что текущий акаунт включен(работает)
    @Override
    public boolean isEnabled() {
        return true;
    }

    //нужно что бы получать данные аутентифицированного пользователя
    public Person getPerson() {
        return person;
    }
}
