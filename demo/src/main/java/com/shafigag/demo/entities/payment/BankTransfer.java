package com.shafigag.demo.entities.payment;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class BankTransfer extends Payment{
    //iban (min 15, max 34), bankName

    private String iban;

    private String bankName;
}
