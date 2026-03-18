package org.example.config;

import org.example.annotations.MyBean;
import org.example.annotations.MyConfiguration;
import org.example.model.Account;
import org.example.model.Order;
import org.example.model.Person;
import org.example.model.User;

@MyConfiguration
public class AppConfig {

    @MyBean
    public Account account() {
        return new Account();
    }

    public Order order(){
        return new Order();
    }

    @MyBean
    public Person person() {
        return new Person();
    }

    public User user() {
        return new User();
    }
}
