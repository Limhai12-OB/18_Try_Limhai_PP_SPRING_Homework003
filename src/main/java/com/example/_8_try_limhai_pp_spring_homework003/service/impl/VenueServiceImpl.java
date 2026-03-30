package com.example._8_try_limhai_pp_spring_homework003.service.impl;

import com.example._8_try_limhai_pp_spring_homework003.exception.DuplicateException;
import com.example._8_try_limhai_pp_spring_homework003.exception.NotFoundExceptionHandler;
import com.example._8_try_limhai_pp_spring_homework003.model.Venue;
import com.example._8_try_limhai_pp_spring_homework003.model.request.VenueRequest;

import com.example._8_try_limhai_pp_spring_homework003.model.response.VenueResponse;
import com.example._8_try_limhai_pp_spring_homework003.repository.VenueRepository;
import com.example._8_try_limhai_pp_spring_homework003.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;
    private final ModelMapper mapper = new ModelMapper();

    @Override
    public VenueResponse getVenueById(Integer venueId) {
        VenueResponse venueResponse = venueRepository.getVenueById(venueId);
        if (venueResponse == null){
            throw new NotFoundExceptionHandler("Venue with ID " + venueId + "not found");
        }
        return venueRepository.getVenueById(venueId);
    }


@Override
public List<VenueResponse> getAllVenue(Integer page, Integer size) {
    List<VenueResponse> venueResponses  =  venueRepository.getAllVenue(page, size);
    if (venueResponses == null){
        throw new NotFoundExceptionHandler("No venues found");
    }
    return venueRepository.getAllVenue(page, size);
}


    @Override
    public VenueResponse addVenue(VenueRequest venueRequest) {
        String name = venueRequest.getVenueName().trim();
        String location = venueRequest.getLocation().trim();
        Venue existingVenue = venueRepository.findByName(name);
        if (existingVenue != null) {
            throw new DuplicateException("Venue name already exists");
        }
        Venue venue = new Venue();
        venue.setVenueName(name);
        venue.setLocation(location);
        int result = venueRepository.addVenue(venue);
        if (result == 0) {
            throw new DuplicateException("Failed to create venue");
        }
        return mapper.map(venue, VenueResponse.class);
    }


    @Override
    public VenueResponse updateVenue(Integer venueId, VenueRequest venueRequest) {
        int updated = venueRepository.updateVenue(
                venueId,
                venueRequest.getVenueName(),
                venueRequest.getLocation()
        );

        if (updated == 0) {
            throw new RuntimeException("Venue not found with id: " + venueId);
        }

        Venue venue = new Venue();
        venue.setVenueId(venueId);
        venue.setVenueName(venueRequest.getVenueName());
        venue.setLocation(venueRequest.getLocation());

        return mapper.map(venue, VenueResponse.class);
    }

    @Override
    public VenueResponse deleteVenue(Integer venueId) {
        return venueRepository.deleteVenue(venueId);
    }



}
