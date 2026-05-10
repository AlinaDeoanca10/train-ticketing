package ro.siemens.trainticketing.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ro.siemens.trainticketing.dto.BookingRequest;
import ro.siemens.trainticketing.dto.BookingResponse;
import ro.siemens.trainticketing.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public BookingResponse bookTickets(@Valid @RequestBody BookingRequest request) {
        return bookingService.bookTickets(request);
    }
}