package com.example._8_try_limhai_pp_spring_homework003.service;

import com.example._8_try_limhai_pp_spring_homework003.model.request.AttendeeRequest;
import com.example._8_try_limhai_pp_spring_homework003.model.response.AttendeeResponse;

import java.util.List;

public interface AttendeeService {
    List<AttendeeResponse> getAllAttendee( Integer page,  Integer size);

    AttendeeResponse getAttendeeById( Integer attendeeId);

    AttendeeResponse addAttendee(AttendeeRequest attendeeRequest);

    AttendeeResponse updateAttendee( Integer attendeeId, AttendeeRequest attendeeRequest);

    AttendeeResponse deleteAttendee( Integer attendeeId);
}
