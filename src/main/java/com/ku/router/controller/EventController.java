package com.ku.router.controller;

import com.ku.router.entity.Event;
import com.ku.router.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/events")
@RequiredArgsConstructor
@Tag(name = "Event API", description = "API for managing events")
public class EventController {

    private final EventService eventService;



    @GetMapping("/upcoming")
    @Operation(summary = "Get upcoming events")
    public ResponseEntity <List<Event>> getUpcomingEvents(){

        return ResponseEntity.ok( eventService.getUpComingEvents());
    }

    @PostMapping("/create")
    
    @Operation(summary = "Create-event")
    public ResponseEntity<Event> createEvent(@RequestBody Event event){

        return ResponseEntity.ok(eventService.createEvent(event));
    }

    @GetMapping("/past-event")
    public ResponseEntity<List<Event>> getPastEvents(){

        List<Event> events=eventService.getPastEvent();

        return ResponseEntity.ok(events);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEvent(@PathVariable Long id) {

        eventService.deleteEvent(id);

        return ResponseEntity.ok("Event deleted successfully");
    }





}
