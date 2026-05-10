package ro.siemens.trainticketing.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BookingResponse {

    private Long bookingId;
    private String trainNumber;
    private String customerEmail;
    private int numberOfTickets;
    private String message;
}