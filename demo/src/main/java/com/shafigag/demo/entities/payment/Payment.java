package com.shafigag.demo.entities.payment;

import com.shafigag.demo.entities.users.Student;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;

@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public abstract class Payment {
    //id, amount (BigDecimal ≥0), createdAt, student (ManyToOne, LAZY)

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private Instant createdAt;


    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
}
