package com.example.bank_card_management.common;

import com.example.bank_card_management.config.MaskingConfig;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class MaskedValueFactory {

    private final MaskingConfig maskingConfig;

    public MaskedCardNumber createCardNumber(String value) {
        return new MaskedCardNumber(maskingConfig, value);
    }

}
