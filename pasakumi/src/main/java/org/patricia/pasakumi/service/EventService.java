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

    /**
     * Get a list of all events.
     */
    public List<Event> getAllEvents() {
        return repo.findAll();
    }

    /**
     * Create a new event.
     * - Event date cannot be in the past.
     * - New event always starts with 0 participants.
     */
    public Event createEvent(Event event) {

        // ❌ Event cannot be in the past
        if (event.getDate().isBefore(LocalDate.now())) {
            return null; // frontend will show error
        }

        // When creating a new event, set participants to 0
        event.setCurrentParticipants(0);

        return repo.save(event);
    }

    /**
     * Sign up for an event.
     * - Cannot sign up if event is full.
     */
    public Event signUp(Long eventId) {
        Event event = repo.findById(eventId).orElse(null);

        if (event == null)
            return null;

        // ❌ Full
        if (event.getCurrentParticipants() >= event.getMaxParticipants()) {
            return null;
        }

        // ➕ Add participant
        event.setCurrentParticipants(event.getCurrentParticipants() + 1);

        return repo.save(event);
    }

    /**
     * Cancel event participation.
     */
    public Event cancelParticipation(Long eventId) {
        Event event = repo.findById(eventId).orElse(null);

        if (event == null)
            return null;

        // Avoid negative numbers
        if (event.getCurrentParticipants() > 0) {
            event.setCurrentParticipants(event.getCurrentParticipants() - 1);
        }

        return repo.save(event);
    }
    
}
