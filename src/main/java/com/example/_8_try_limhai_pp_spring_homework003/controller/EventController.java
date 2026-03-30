package com.example._8_try_limhai_pp_spring_homework003.controller;

import com.example._8_try_limhai_pp_spring_homework003.model.response.ApiResponse;
import com.example._8_try_limhai_pp_spring_homework003.model.response.EventResponse;
import com.example._8_try_limhai_pp_spring_homework003.service.EventService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<EventResponse>>> getAllEvents(
            @Positive(message = "Page cannot be zero or negative")
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10")
            @Positive(message = "Size cannot be zero or negative") Integer size) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<List<EventResponse>>builder()
                        .timestamp(Instant.now())
                        .message("Get all events success")
                        .payload(eventService.getAllEvents(page, size))
                        .build()
        );
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<ApiResponse<EventResponse>> getEventById(@PathVariable Integer eventId) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<EventResponse>builder()
                        .timestamp(Instant.now())
                        .message("Get event by id success")
                        .payload(eventService.getEventById(eventId))
                        .build()
        );
    }
}
