package com.example.bank_card_management.common;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class SomeDto {

    private MaskedCardNumber cardNumber;

    private String a = "asd";

    public SomeDto(MaskedCardNumber cardNumber) {
        this.cardNumber = cardNumber;
    }

}
