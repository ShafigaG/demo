package com.shafigag.demo.entities.users;

import com.shafigag.demo.entities.payment.Payment;
import jakarta.persistence.*;

import java.util.List;


@DiscriminatorValue(value = "STUDENT")
public class Student extends Person{
    @Column(name = "grade_level")
    private int gradeLevel;

    @OneToMany(mappedBy = "student", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    private List<Payment> payments;
}
