package com.example._8_try_limhai_pp_spring_homework003.service.impl;

import com.example._8_try_limhai_pp_spring_homework003.exception.DuplicateException;
import com.example._8_try_limhai_pp_spring_homework003.exception.NotFoundExceptionHandler;

import com.example._8_try_limhai_pp_spring_homework003.model.request.AttendeeRequest;
import com.example._8_try_limhai_pp_spring_homework003.model.response.AttendeeResponse;
import com.example._8_try_limhai_pp_spring_homework003.repository.AttendeeRepository;
import com.example._8_try_limhai_pp_spring_homework003.service.AttendeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {

    private final AttendeeRepository attendeeRepository;

    @Override
    public List<AttendeeResponse> getAllAttendee(Integer page, Integer size) {
        List<AttendeeResponse> attendee  =  attendeeRepository.getAllAttendee(page, size);
        if (attendee == null){
            throw new NotFoundExceptionHandler("No venues found");
        }
        return attendeeRepository.getAllAttendee(page, size);
    }

    @Override
    public AttendeeResponse getAttendeeById(Integer attendeeId) {
        AttendeeResponse attendeeResponse = attendeeRepository.getAttendeeById(attendeeId);
        if(attendeeResponse == null ){
            throw new NotFoundExceptionHandler(" Attendee with id " + attendeeId + " not found");
        }
        return attendeeRepository.getAttendeeById(attendeeId);
    }

    @Override
    public AttendeeResponse addAttendee(AttendeeRequest attendeeRequest) {
        int existingCount = attendeeRepository.countByAttendeeName(attendeeRequest.getAttendeeName());

        if (existingCount > 0) {
            throw new DuplicateException("attendee name already exist");
        }

        AttendeeResponse attendeeResponse = attendeeRepository.addAttendee(attendeeRequest);
        if (attendeeResponse == null) {
            throw new NotFoundExceptionHandler("failed to add new attendee");
        }
        return attendeeResponse;
    }

    @Override
    public AttendeeResponse updateAttendee(Integer attendeeId, AttendeeRequest attendeeRequest) {
        AttendeeResponse attendeeResponse = attendeeRepository.updateAttendee(attendeeId,attendeeRequest);
        if(attendeeResponse == null ){
            throw new NotFoundExceptionHandler("update failed");
        }
        return attendeeRepository.updateAttendee(attendeeId, attendeeRequest);
    }

    @Override
    public AttendeeResponse deleteAttendee(Integer attendeeId) {
        AttendeeResponse attendeeResponse = attendeeRepository.deleteAttendee(attendeeId);
        if (attendeeResponse == null){
            throw new NotFoundExceptionHandler(" Attendee with id " + attendeeId + " not found");
        }
        return attendeeRepository.deleteAttendee(attendeeId);
    }
}
