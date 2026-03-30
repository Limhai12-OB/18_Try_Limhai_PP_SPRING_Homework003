package com.example._8_try_limhai_pp_spring_homework003.service.impl;

import com.example._8_try_limhai_pp_spring_homework003.exception.NotFoundExceptionHandler;
import com.example._8_try_limhai_pp_spring_homework003.model.response.AttendeeResponse;
import com.example._8_try_limhai_pp_spring_homework003.model.response.EventResponse;
import com.example._8_try_limhai_pp_spring_homework003.repository.EventRepository;
import com.example._8_try_limhai_pp_spring_homework003.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;

    @Override
    public List<EventResponse> getAllEvents(Integer page, Integer size) {
        List<EventResponse> events = eventRepository.getAllEvents(page, size);
        if (events == null) {
            throw new NotFoundExceptionHandler("No events found");
        }
        for (EventResponse event : events) {
            List<AttendeeResponse> attendees =
                    eventRepository.getAttendeesByEventId(event.getEventId());
            event.setAttendees(attendees);
        }
        return events;
    }

    @Override
    public EventResponse getEventById(Integer eventId) {
        EventResponse event = eventRepository.getEventById(eventId)
                .orElseThrow(() -> new NotFoundExceptionHandler("Event not found with id: " + eventId));
        List<AttendeeResponse> attendees=eventRepository.getAttendeesByEventId(eventId);
        event.setAttendees(attendees);
        return event;
    }
}
