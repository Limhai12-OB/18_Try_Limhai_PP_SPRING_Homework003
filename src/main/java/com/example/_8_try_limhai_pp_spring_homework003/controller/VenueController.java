package com.example._8_try_limhai_pp_spring_homework003.controller;

import com.example._8_try_limhai_pp_spring_homework003.model.Venue;
import com.example._8_try_limhai_pp_spring_homework003.model.request.VenueRequest;
import com.example._8_try_limhai_pp_spring_homework003.model.response.ApiResponse;
import com.example._8_try_limhai_pp_spring_homework003.model.response.VenueResponse;
import com.example._8_try_limhai_pp_spring_homework003.service.VenueService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/venues")
@RequiredArgsConstructor
public class VenueController {
    private final VenueService venueService;

    @GetMapping()
    public ResponseEntity<ApiResponse<List<VenueResponse>>> getAllUser(@Positive(message = "Page cannot zero or negative") @RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") @Positive(message = "Size cannot zero or negative") Integer size){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<List<VenueResponse>>builder()
                        .timestamp(Instant.now())
                        .message("Get all venue succ")
                        .payload(venueService.getAllVenue(page, size))
                        .build()
        );
    }

    @GetMapping("{venueId}")
    public ResponseEntity<ApiResponse<VenueResponse>> getVenueById(@PathVariable @Positive(message = "User id cannot negative and zero") Integer venueId){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<VenueResponse>builder()
                        .timestamp(Instant.now())
                        .message("Get venue with ID " + venueId + "successfully")
                        .payload(venueService.getVenueById(venueId))
                        .build()
        );
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<VenueResponse>> addVenue(@RequestBody @Valid VenueRequest venueRequest){
        return  ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<VenueResponse>builder()
                        .timestamp(Instant.now())
                        .message("Create venue successfully")
                        .payload(venueService.addVenue(venueRequest))
                        .build()
        );
    }

    @PutMapping("{venueId}")
    public ResponseEntity<ApiResponse<VenueResponse>> updateVenue(@PathVariable @Positive(message = "User id cannot negative and zero") Integer venueId, @RequestBody VenueRequest venueRequest){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<VenueResponse>builder()
                        .timestamp(Instant.now())
                        .message("Updated ")
                        .payload(venueService.updateVenue(venueId, venueRequest))
                        .build()
        );
    }

    @DeleteMapping("{venueId}")
    public ResponseEntity<ApiResponse<VenueResponse>> deleteVenue(@PathVariable @Positive(message = "User id cannot negative and zero") Integer venueId){
        return ResponseEntity.status(HttpStatus.OK).body(
                ApiResponse.<VenueResponse>builder()
                        .timestamp(Instant.now())
                        .message("deleted ")
                        .payload(venueService.deleteVenue(venueId))
                        .build()
        );
    }



}
