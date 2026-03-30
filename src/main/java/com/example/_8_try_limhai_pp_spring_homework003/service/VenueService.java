package com.example._8_try_limhai_pp_spring_homework003.service;

import com.example._8_try_limhai_pp_spring_homework003.model.Venue;
import com.example._8_try_limhai_pp_spring_homework003.model.request.VenueRequest;
import com.example._8_try_limhai_pp_spring_homework003.model.response.ApiResponse;
import com.example._8_try_limhai_pp_spring_homework003.model.response.VenueResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;

import java.util.List;


public interface VenueService {
    VenueResponse getVenueById(Integer venueId);

    List<VenueResponse> getAllVenue(Integer page, Integer size);

    VenueResponse addVenue(VenueRequest venueRequest);


    VenueResponse updateVenue(  Integer venueId, VenueRequest venueRequest);


    VenueResponse deleteVenue(  Integer venueId);
}
