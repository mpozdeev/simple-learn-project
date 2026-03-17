package org.example.model;

import org.example.annotations.MyValue;

import java.util.Objects;

public class Person {

    @MyValue("person.id")
    private Long id;

    public Person() {
    }

    public Person(Long id) {
        this.id = id;
    }

    public void printHello(){
        System.out.println("I'm Person - Hello from context!!!");
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(id, person.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
