package com.example._8_try_limhai_pp_spring_homework003.model.request;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VenueRequest {

    @NotBlank(message = "Name cannot blank")
    private String venueName;
    @NotBlank(message = "location cannot blank")
    private String location;
}
