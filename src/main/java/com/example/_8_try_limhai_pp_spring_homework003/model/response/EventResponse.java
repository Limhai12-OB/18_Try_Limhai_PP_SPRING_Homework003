package com.example._8_try_limhai_pp_spring_homework003.model.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventResponse {
    private Integer eventId;
    private String eventName;
    private LocalDate eventDate;
    private VenueResponse venue;
    private List<AttendeeResponse> attendees;
}
