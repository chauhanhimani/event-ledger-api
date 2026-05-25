package com.mphasis.eventledgerapi.controller;
import com.mphasis.eventledgerapi.dto.BalanceResponseDTO;
import com.mphasis.eventledgerapi.dto.EventRequestDTO;
import com.mphasis.eventledgerapi.dto.EventResponseDTO;
import com.mphasis.eventledgerapi.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @PostMapping("/events")
    public ResponseEntity<EventResponseDTO> createEvent(
            @Valid @RequestBody EventRequestDTO requestDTO) {

        EventResponseDTO responseDTO =
                eventService.createEvent(requestDTO);

        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    @GetMapping("/events/{eventId}")
    public ResponseEntity<EventResponseDTO> getEventById(
            @PathVariable String eventId) {

        return ResponseEntity.ok(
                eventService.getEventById(eventId)
        );
    }

    @GetMapping("/events")
    public ResponseEntity<List<EventResponseDTO>> getEventsByAccount(
            @RequestParam("account") String accountId) {

        return ResponseEntity.ok(
                eventService.getEventsByAccount(accountId)
        );
    }

    @GetMapping("/accounts/{accountId}/balance")
    public ResponseEntity<BalanceResponseDTO> getAccountBalance(
            @PathVariable String accountId) {

        return ResponseEntity.ok(
                eventService.getAccountBalance(accountId)
        );
    }
}