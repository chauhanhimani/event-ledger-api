package com.mphasis.eventledgerapi.service;
import com.mphasis.eventledgerapi.dto.BalanceResponseDTO;
import com.mphasis.eventledgerapi.dto.EventRequestDTO;
import com.mphasis.eventledgerapi.dto.EventResponseDTO;

import java.util.List;
public interface EventService {
    EventResponseDTO createEvent(EventRequestDTO requestDTO);

    EventResponseDTO getEventById(String eventId);

    List<EventResponseDTO> getEventsByAccount(String accountId);

    BalanceResponseDTO getAccountBalance(String accountId);
}
