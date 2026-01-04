package com.example.bank_card_management.common;

import com.example.bank_card_management.config.MaskingConfig;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = {
        MaskedValueFactory.class,
        MaskingConfig.class
})
public class MaskedValueFactoryTest {

    @Autowired
    private MaskedValueFactory maskedValueFactory;

    @Test
    void createMaskedCardNumberTest() {
        var cardNumber = "1234567891011121";

        var result = maskedValueFactory.createCardNumber(cardNumber);

        Assertions.assertEquals("************1121", result.getMaskedValue());
        Assertions.assertEquals(cardNumber, result.value());
    }

}
