package com.example._8_try_limhai_pp_spring_homework003.model.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse <T> {
    private Instant timestamp;
    private String message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T payload;


}