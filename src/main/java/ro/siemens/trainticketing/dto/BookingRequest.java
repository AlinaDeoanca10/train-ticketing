package ro.siemens.trainticketing.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingRequest {

    @NotNull
    private Long trainId;

    @Email
    @NotNull
    private String customerEmail;

    @Min(1)
    private int numberOfTickets;
}