package com.mphasis.eventledgerapi.service;
import com.mphasis.eventledgerapi.dto.BalanceResponseDTO;
import com.mphasis.eventledgerapi.dto.EventRequestDTO;
import com.mphasis.eventledgerapi.dto.EventResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;
public interface EventService {
    EventResponseDTO createEvent(EventRequestDTO requestDTO);

    EventResponseDTO getEventById(String eventId);

    Page<EventResponseDTO> getEventsByAccount(
            String accountId,
            int page,
            int size
    );

    BalanceResponseDTO getAccountBalance(String accountId);
}
