package com.shafigag.demo.entities.payment;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class CardPayment extends Payment{
    //cardLast4 (exactly 4), cardBrand (ENUM: VISA, MASTERCARD, AMEX, OTHER)

    private String cardLast4;

    private CardBrand cardBrand;
}
