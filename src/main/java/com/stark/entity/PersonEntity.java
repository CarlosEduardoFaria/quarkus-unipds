package com.stark.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class PersonEntity extends PanacheEntity {

    public String name;
    public int age;
    public int yearBirth;

    public static List<PersonEntity> findByName(String name) {
        return find("name", name).list();
    }

    public static List<PersonEntity> findByYear(int year) {
        return find("yearBirth", year).list();
    }

    public static List<PersonEntity> findByAge(int age) {
        return find("age", age).list();
    }
}
