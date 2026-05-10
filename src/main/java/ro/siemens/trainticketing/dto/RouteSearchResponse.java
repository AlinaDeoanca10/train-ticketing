package ro.siemens.trainticketing.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalTime;
import java.util.List;

@Getter
@Builder
public class RouteSearchResponse {

    private String type;
    private List<Segment> segments;
    private String message;

    @Getter
    @Builder
    public static class Segment {
        private String trainNumber;
        private String from;
        private String to;
        private LocalTime departureTime;
        private LocalTime arrivalTime;
    }
}