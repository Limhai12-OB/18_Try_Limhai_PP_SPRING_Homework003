package com.example._8_try_limhai_pp_spring_homework003.service;

import com.example._8_try_limhai_pp_spring_homework003.model.response.EventResponse;

import java.util.List;

public interface EventService {
    List<EventResponse> getAllEvents(Integer page, Integer size);
    EventResponse getEventById(Integer eventId);
}
