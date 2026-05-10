package ro.siemens.trainticketing.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalTime;

@Getter
@Builder
public class TrainAdminResponse {

    private Long id;
    private String trainNumber;
    private int capacity;
    private Long routeId;
    private String routeName;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private boolean delayed;
    private int delayMinutes;
}