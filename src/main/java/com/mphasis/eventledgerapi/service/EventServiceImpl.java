package com.mphasis.eventledgerapi.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mphasis.eventledgerapi.dto.BalanceResponseDTO;
import com.mphasis.eventledgerapi.dto.EventRequestDTO;
import com.mphasis.eventledgerapi.dto.EventResponseDTO;
import com.mphasis.eventledgerapi.entity.Event;
import com.mphasis.eventledgerapi.enums.EventType;
import com.mphasis.eventledgerapi.exceptions.ResourceNotFoundException;
import com.mphasis.eventledgerapi.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final ObjectMapper objectMapper;

    @Override
    public EventResponseDTO createEvent(EventRequestDTO requestDTO) {

        return eventRepository.findByEventId(requestDTO.getEventId())
                .map(this::mapToResponseDTO)
                .orElseGet(() -> {

                    Event event = Event.builder()
                            .eventId(requestDTO.getEventId())
                            .accountId(requestDTO.getAccountId())
                            .type(requestDTO.getType())
                            .amount(requestDTO.getAmount())
                            .currency(requestDTO.getCurrency())
                            .eventTimestamp(requestDTO.getEventTimestamp())
                            .metadata(convertMetadataToJson(requestDTO.getMetadata()))
                            .build();

                    Event savedEvent = eventRepository.save(event);

                    return mapToResponseDTO(savedEvent);
                });
    }

    @Override
    public EventResponseDTO getEventById(String eventId) {

        Event event = eventRepository.findByEventId(eventId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Event not found with id: " + eventId
                        ));

        return mapToResponseDTO(event);
    }

    @Override
    public Page<EventResponseDTO> getEventsByAccount(
            String accountId,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size);

        return eventRepository
                .findByAccountIdOrderByEventTimestampAsc(accountId, pageable)
                .map(this::mapToResponseDTO);
    }

    @Override
    public BalanceResponseDTO getAccountBalance(String accountId) {

        List<Event> events =
                eventRepository.findByAccountIdOrderByEventTimestampAsc(accountId);

        BigDecimal balance = BigDecimal.ZERO;
        String currency = "USD";

        for (Event event : events) {

            currency = event.getCurrency();

            if (event.getType() == EventType.CREDIT) {
                balance = balance.add(event.getAmount());
            } else {
                balance = balance.subtract(event.getAmount());
            }
        }

        return BalanceResponseDTO.builder()
                .accountId(accountId)
                .balance(balance)
                .currency(currency)
                .build();
    }

    private EventResponseDTO mapToResponseDTO(Event event) {

        return EventResponseDTO.builder()
                .eventId(event.getEventId())
                .accountId(event.getAccountId())
                .type(event.getType())
                .amount(event.getAmount())
                .currency(event.getCurrency())
                .eventTimestamp(event.getEventTimestamp())
                .metadata(convertJsonToMap(event.getMetadata()))
                .build();
    }

    private String convertMetadataToJson(Map<String, Object> metadata) {

        if (metadata == null) {
            return null;
        }

        try {
            return objectMapper.writeValueAsString(metadata);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error converting metadata to JSON");
        }
    }

    private Map<String, Object> convertJsonToMap(String metadata) {

        if (metadata == null) {
            return null;
        }

        try {
            return objectMapper.readValue(metadata, Map.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error converting JSON to metadata");
        }
    }
}