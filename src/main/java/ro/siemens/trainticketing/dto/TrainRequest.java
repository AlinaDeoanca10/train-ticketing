package ro.siemens.trainticketing.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Getter
@Setter
public class TrainRequest {

    @NotBlank
    private String trainNumber;

    @Min(1)
    private int capacity;

    @NotNull
    private Long routeId;

    @NotNull
    private LocalTime departureTime;

    @NotNull
    private LocalTime arrivalTime;
}