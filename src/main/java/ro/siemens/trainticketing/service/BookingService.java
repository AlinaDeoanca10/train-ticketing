package ro.siemens.trainticketing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.siemens.trainticketing.dto.BookingRequest;
import ro.siemens.trainticketing.dto.BookingResponse;
import ro.siemens.trainticketing.exception.NotEnoughSeatsException;
import ro.siemens.trainticketing.exception.NotFoundException;
import ro.siemens.trainticketing.model.Booking;
import ro.siemens.trainticketing.model.Train;
import ro.siemens.trainticketing.repository.BookingRepository;
import ro.siemens.trainticketing.repository.TrainRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final TrainRepository trainRepository;
    private final BookingRepository bookingRepository;
    private final EmailService emailService;

    @Transactional
    public BookingResponse bookTickets(BookingRequest request) {
        Train train = trainRepository.findById(request.getTrainId())
                .orElseThrow(() -> new NotFoundException("Train not found."));

        int alreadyBookedTickets = bookingRepository.countBookedTicketsForTrain(train.getId());
        int availableSeats = train.getCapacity() - alreadyBookedTickets;

        if (request.getNumberOfTickets() > availableSeats) {
            throw new NotEnoughSeatsException("Not enough seats available for this train.");
        }

        Booking booking = Booking.builder()
                .train(train)
                .customerEmail(request.getCustomerEmail())
                .numberOfTickets(request.getNumberOfTickets())
                .bookingTime(LocalDateTime.now())
                .build();

        Booking savedBooking = bookingRepository.save(booking);

        emailService.sendBookingConfirmation(request.getCustomerEmail(), savedBooking);

        return BookingResponse.builder()
                .bookingId(savedBooking.getId())
                .trainNumber(train.getTrainNumber())
                .customerEmail(savedBooking.getCustomerEmail())
                .numberOfTickets(savedBooking.getNumberOfTickets())
                .message("Booking confirmed. Confirmation email sent.")
                .build();
    }
}