package com.example.jwtsecurity.practise;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private String city;

    public User(){}

    public User(String name,int age,String city){
        this.name = name;
        this.city = city;
        this.age = age;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId(){ return id;}

    public String getName(){ return  name;}

    public int getAge(){return age;}

    public String getCity(){return city;}
}
