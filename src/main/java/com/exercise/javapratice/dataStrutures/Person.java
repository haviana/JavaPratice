package com.exercise.javapratice.dataStrutures;

import java.util.Objects;

public record Person(String name, int age) {
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof Person)) return false;
        Person person = (Person) o;
        return this.name.equals(person.name) && this.age == person.age;
    }

    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }
}
