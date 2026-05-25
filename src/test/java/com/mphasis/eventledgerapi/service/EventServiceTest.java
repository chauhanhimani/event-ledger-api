package com.mphasis.eventledgerapi.service;

import com.mphasis.eventledgerapi.dto.BalanceResponseDTO;
import com.mphasis.eventledgerapi.dto.EventRequestDTO;
import com.mphasis.eventledgerapi.dto.EventResponseDTO;
import com.mphasis.eventledgerapi.enums.EventType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class EventServiceTest {

    @Autowired
    private EventService eventService;

    @Test
    void shouldCreateEventSuccessfully() {

        EventRequestDTO requestDTO = EventRequestDTO.builder()
                .eventId("test-001")
                .accountId("acct-test")
                .type(EventType.CREDIT)
                .amount(BigDecimal.valueOf(100))
                .currency("USD")
                .eventTimestamp(Instant.now())
                .build();

        EventResponseDTO responseDTO =
                eventService.createEvent(requestDTO);

        assertEquals("test-001", responseDTO.getEventId());
    }

    @Test
    void shouldCalculateBalanceCorrectly() {

        EventRequestDTO creditEvent = EventRequestDTO.builder()
                .eventId("test-002")
                .accountId("acct-balance")
                .type(EventType.CREDIT)
                .amount(BigDecimal.valueOf(200))
                .currency("USD")
                .eventTimestamp(Instant.now())
                .build();

        EventRequestDTO debitEvent = EventRequestDTO.builder()
                .eventId("test-003")
                .accountId("acct-balance")
                .type(EventType.DEBIT)
                .amount(BigDecimal.valueOf(50))
                .currency("USD")
                .eventTimestamp(Instant.now())
                .build();

        eventService.createEvent(creditEvent);
        eventService.createEvent(debitEvent);

        BalanceResponseDTO balanceResponseDTO =
                eventService.getAccountBalance("acct-balance");

        assertEquals(
                0,
                BigDecimal.valueOf(150).compareTo(balanceResponseDTO.getBalance())
        );
    }
}
