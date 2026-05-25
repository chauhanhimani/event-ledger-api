package com.mphasis.eventledgerapi.repository;
import com.mphasis.eventledgerapi.entity.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Long> {

    Optional<Event> findByEventId(String eventId);

    Page<Event> findByAccountIdOrderByEventTimestampAsc(
            String accountId,
            Pageable pageable
    );
    List<Event> findByAccountIdOrderByEventTimestampAsc(String accountId);

    boolean existsByEventId(String eventId);
}