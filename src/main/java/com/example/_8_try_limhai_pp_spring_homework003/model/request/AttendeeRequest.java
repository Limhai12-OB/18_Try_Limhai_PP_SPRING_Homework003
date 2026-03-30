package com.example._8_try_limhai_pp_spring_homework003.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendeeRequest {
    @NotBlank(message = "name cannot blank")
    private String attendeeName;
    @NotBlank(message = "email cannot blank")
    private String email;
}
