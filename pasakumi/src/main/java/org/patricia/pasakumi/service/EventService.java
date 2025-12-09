package org.patricia.pasakumi.service;

import org.patricia.pasakumi.model.Event;
import org.patricia.pasakumi.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EventService {

    private final EventRepository repo;

    public EventService(EventRepository repo) {
        this.repo = repo;
    }

    public List<Event> getAllEvents() {
        return repo.findAll();
    }

    public Event createEvent(Event event) {

        if (event.getDate().isBefore(LocalDate.now())) {
            return null;
        }

        event.setCurrentParticipants(0);

        return repo.save(event);
    }

    public Event signUp(Long eventId) {
        Event event = repo.findById(eventId).orElse(null);

        if (event == null)
            return null;

        if (event.getCurrentParticipants() >= event.getMaxParticipants()) {
            return null;
        }

        event.setCurrentParticipants(event.getCurrentParticipants() + 1);

        return repo.save(event);
    }

    public Event cancelParticipation(Long eventId) {
        Event event = repo.findById(eventId).orElse(null);

        if (event == null)
            return null;

        if (event.getCurrentParticipants() > 0) {
            event.setCurrentParticipants(event.getCurrentParticipants() - 1);
        }

        return repo.save(event);
    }

}
