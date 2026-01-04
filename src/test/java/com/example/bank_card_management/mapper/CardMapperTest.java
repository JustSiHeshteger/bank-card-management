package com.example.bank_card_management.mapper;

import com.example.bank_card_management.common.MaskedValueFactory;
import com.example.bank_card_management.config.MaskingConfig;
import com.example.bank_card_management.dto.CardDto;
import com.example.bank_card_management.entity.CardEntity;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = {
        MaskedValueFactory.class,
        MaskingConfig.class,
        CardMapperImpl.class
})
public class CardMapperTest {

    @Autowired
    private CardMapperImpl cardMapper;
    @Autowired
    private MaskedValueFactory maskedValueFactory;

    @Test
    void mapFromDtoToEntityTest() {
        var cardNumber = "1234567891011121";
        var dto = new CardDto()
                .setId(1L)
                .setCardNumber(maskedValueFactory.createCardNumber(cardNumber));

        var result = cardMapper.toEntity(dto);

        Assertions.assertEquals(1L, result.getId());
        Assertions.assertEquals(cardNumber, result.getCardNumber());
    }

    @Test
    void mapFromEntityToDtoTest() {
        var cardNumber = "1234567891011121";
        var entity = new CardEntity()
                .setId(1L)
                .setCardNumber(cardNumber);

        var result = cardMapper.toDto(entity);

        Assertions.assertEquals(1L, result.getId());
        Assertions.assertEquals(cardNumber, result.getCardNumber().value());
    }

}
