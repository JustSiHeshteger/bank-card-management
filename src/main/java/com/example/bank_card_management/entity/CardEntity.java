package com.example.bank_card_management.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Entity
@Accessors(chain = true)
public class CardEntity {

    @Id
    @Column(name = "id")
    private Long id;

    @Column(name = "cardNumber")
    private String cardNumber;

}
