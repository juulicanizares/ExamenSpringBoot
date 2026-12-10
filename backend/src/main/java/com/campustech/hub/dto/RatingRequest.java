package com.campustech.hub.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RatingRequest(
        @Min(1)
        @Max(5)
        @NotNull(message = "El rating es obligatorio")
        @Size(min = 1, max = 200, message = "El rating debe tener entre 1 y 200 caracteres")
        Integer score

) {
}
