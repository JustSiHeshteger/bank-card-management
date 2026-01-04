package com.example.bank_card_management.service;

import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import com.example.bank_card_management.common.MaskedValueFactory;
import com.example.bank_card_management.config.MaskingConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
    properties = "application.masking.enabled=false",
    classes = {
        MaskingConfig.class,
        MaskedValueFactory.class,
        MaskingService.class
    }
)
public class MaskingServiceTest {

    @Autowired
    private MaskingService maskingService;

    private ListAppender<ILoggingEvent> listAppender;

    @BeforeEach
    void setUp() {
        Logger logger = (Logger) LoggerFactory.getLogger(MaskingService.class);
        listAppender = new ListAppender<>();
        listAppender.start();
        logger.addAppender(listAppender);
    }

    @AfterEach
    void tearDown() {
        listAppender.stop();
    }

    @Test
    void test() {
        var cardNumber = "1234567891011121";

        maskingService.maskedLogTestMethod(cardNumber);

        var logs = listAppender.list;

        Assertions.assertEquals("log cardNumber: 1234567891011121", logs.get(0).getFormattedMessage());
        Assertions.assertEquals("log someDto: SomeDto(cardNumber=1234567891011121, a=asd)", logs.get(1).getFormattedMessage());
    }

}
