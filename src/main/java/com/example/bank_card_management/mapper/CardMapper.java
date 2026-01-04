package com.example.bank_card_management.mapper;

import com.example.bank_card_management.common.MaskedCardNumber;
import com.example.bank_card_management.common.MaskedValueFactory;
import com.example.bank_card_management.dto.CardDto;
import com.example.bank_card_management.entity.CardEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring",
    uses = {
        MaskedValueFactory.class
    }
)
public abstract class CardMapper {

    @Autowired
    protected MaskedValueFactory maskedValueFactory;

    @Mapping(source = "id", target = "id")
    @Mapping(target = "cardNumber", qualifiedByName = "toMaskedCardValue")
    public abstract CardDto toDto(CardEntity cardEntity);

    @Mapping(source = "id", target = "id")
    @Mapping(target = "cardNumber", qualifiedByName = "fromMaskedCardValue")
    public abstract CardEntity toEntity(CardDto cardDto);

    @Named("toMaskedCardValue")
    protected MaskedCardNumber toMaskedCardNumber(String cardNumber) {
        return maskedValueFactory.createCardNumber(cardNumber);
    }

    @Named("fromMaskedCardValue")
    protected String fromMaskedCardNumber(MaskedCardNumber cardNumber) {
        return cardNumber.value();
    }

}
