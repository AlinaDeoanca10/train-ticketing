package ro.siemens.trainticketing.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class BookingAdminResponse {

    private Long bookingId;
    private String trainNumber;
    private String customerEmail;
    private int numberOfTickets;
    private LocalDateTime bookingTime;
}