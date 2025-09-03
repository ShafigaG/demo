package com.shafigag.demo.entities.users;


import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;

@DiscriminatorValue(value = "STUDENT")
public class Teacher extends Person{
    @Column(name = "department")
    private String department;

    @Column(name = "salary")
    private Double salary;
}
