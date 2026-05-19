package com.ku.router.service.impl;

import com.ku.router.entity.Event;
import com.ku.router.repository.EventRepository;
import com.ku.router.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    public List<Event> getUpComingEvents() {
        return eventRepository.findByEventDateAfterOrderByEventDateAsc(LocalDateTime.now());

    }
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }
    public List<Event> getPastEvent(){

        return eventRepository.findByEventDateBeforeOrderByEventDateDesc(LocalDateTime.now());
    }
    @Override
    public void deleteEvent(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));

        eventRepository.delete(event);
    }
}
