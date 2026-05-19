package com.ku.router.service;

import com.ku.router.entity.Event;

import java.util.List;

public interface EventService {

    List<Event> getUpComingEvents();

    Event createEvent(Event event);

    List<Event> getPastEvent();

    void deleteEvent(Long id);
}
