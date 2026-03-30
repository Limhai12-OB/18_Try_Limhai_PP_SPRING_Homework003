package com.example._8_try_limhai_pp_spring_homework003.model.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VenueResponse {
    private Integer venueId;
    private String venueName;
    private String location;
}
