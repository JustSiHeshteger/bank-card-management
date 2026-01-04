package com.example.bank_card_management.service;

import com.example.bank_card_management.common.MaskedValueFactory;
import com.example.bank_card_management.common.SomeDto;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Deprecated
@Slf4j
@Service
@AllArgsConstructor
public class MaskingService {

    private final MaskedValueFactory maskedValueFactory;

    public void maskedLogTestMethod(String value) {
        final var cardNumber = maskedValueFactory.createCardNumber(value);
        final var someDto = new SomeDto(cardNumber);

        log.info("log cardNumber: {}", cardNumber);
        log.info("log someDto: {}", someDto);
    }
}
