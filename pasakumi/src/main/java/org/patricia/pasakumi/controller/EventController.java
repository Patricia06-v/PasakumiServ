package org.patricia.pasakumi.controller;

import org.patricia.pasakumi.model.Event;
import org.patricia.pasakumi.service.EventService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @GetMapping
    public List<Event> all() {
        return service.getAllEvents();
    }

    @PostMapping
    public Event create(@RequestBody Event e) {
        return service.createEvent(e);
    }

    @PostMapping("/{id}/signup")
    public Event signup(@PathVariable Long id) {
        return service.signUp(id);
    }

    @PostMapping("/{id}/cancel")
    public Event cancel(@PathVariable Long id) {
        return service.cancelParticipation(id);
    }
}
