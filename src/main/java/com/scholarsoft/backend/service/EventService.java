package com.scholarsoft.backend.service;

import com.scholarsoft.backend.model.Event;
import com.scholarsoft.backend.repository.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAll() {
        return eventRepository.findAll();
    }

    public Optional<Event> getById(UUID id) {
        return eventRepository.findById(id);
    }

    public Event create(Event entity) {
        return eventRepository.save(entity);
    }

    public Event update(UUID id, Event entity) {
        if (!eventRepository.existsById(id)) {
            throw new RuntimeException("Event not found for id: " + id);
        }
        entity.setId(id);
        return eventRepository.save(entity);
    }

    public void delete(UUID id) {
        eventRepository.deleteById(id);
    }
}
