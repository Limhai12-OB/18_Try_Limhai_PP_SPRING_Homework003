package com.example._8_try_limhai_pp_spring_homework003.controller;

import com.example._8_try_limhai_pp_spring_homework003.model.request.AttendeeRequest;
import com.example._8_try_limhai_pp_spring_homework003.model.response.ApiResponse;
import com.example._8_try_limhai_pp_spring_homework003.model.response.AttendeeResponse;
import com.example._8_try_limhai_pp_spring_homework003.service.AttendeeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendees")
@RequiredArgsConstructor
public class AttendeeController {
    private final AttendeeService attendeeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<AttendeeResponse>>> getAllAttendee (@Positive(message = "Page cannot zero or negative") @RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") @Positive(message = "Size cannot zero or negative") Integer size){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<List<AttendeeResponse>>builder()
                        .timestamp(Instant.now())
                        .message("Get all Attendee Suc")
                        .payload(attendeeService.getAllAttendee(page, size))
                        .build()
        );
    }

    @GetMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<AttendeeResponse>> getAttendeeById(@PathVariable
                                                                             @Positive(message = "Id cannot be negaitve or zero") Integer attendeeId){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<AttendeeResponse>builder()
                        .timestamp(Instant.now())
                        .message("Founded")
                        .payload(attendeeService.getAttendeeById(attendeeId))
                        .build()
        );
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<AttendeeResponse>> addAttendee(@RequestBody @Valid AttendeeRequest attendeeRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<AttendeeResponse>builder()
                        .timestamp(Instant.now())
                        .message("Added Suc")
                        .payload(attendeeService.addAttendee(attendeeRequest))
                        .build()
        );
    }

    @PutMapping("{attendeeId}")
    public ResponseEntity<ApiResponse<AttendeeResponse>> updateAttendee(@PathVariable @Positive(message = "Id cannot be negative or zero") Integer attendeeId, @RequestBody AttendeeRequest attendeeRequest){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<AttendeeResponse>builder()
                        .timestamp(Instant.now())
                        .message("Updated Suc")
                        .payload(attendeeService.updateAttendee( attendeeId, attendeeRequest))
                        .build()
        );
    }

    @DeleteMapping("{attendeeId}")
    public ResponseEntity<ApiResponse<AttendeeResponse>> deleteAttendee(@PathVariable  @Positive(message = "Id cannot be negative or zero") Integer attendeeId){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<AttendeeResponse>builder()
                        .timestamp(Instant.now())
                        .message("Deleted Successfully")
                        .payload(attendeeService.deleteAttendee(attendeeId))
                        .build()
        );
    }

}
