package com.example._8_try_limhai_pp_spring_homework003.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventAttendee {
    private Integer eventId;
    private Integer attendeeId;
    private LocalDateTime createdAt;
}