package com.example.bank_card_management.dto;

import com.example.bank_card_management.common.MaskedCardNumber;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class CardDto {

    private Long id;

    private MaskedCardNumber cardNumber;

}
