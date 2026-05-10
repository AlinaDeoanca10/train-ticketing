package ro.siemens.trainticketing.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.siemens.trainticketing.dto.BookingAdminResponse;
import ro.siemens.trainticketing.dto.DelayRequest;
import ro.siemens.trainticketing.exception.NotFoundException;
import ro.siemens.trainticketing.model.Booking;
import ro.siemens.trainticketing.model.Train;
import ro.siemens.trainticketing.repository.BookingRepository;
import ro.siemens.trainticketing.repository.TrainRepository;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminTrainService {

    private final TrainRepository trainRepository;
    private final BookingRepository bookingRepository;
    private final EmailService emailService;

    public List<BookingAdminResponse> getBookingsForTrain(Long trainId) {
        Train train = trainRepository.findById(trainId)
                .orElseThrow(() -> new NotFoundException("Train not found."));

        return bookingRepository.findByTrainId(train.getId())
                .stream()
                .map(booking -> BookingAdminResponse.builder()
                        .bookingId(booking.getId())
                        .trainNumber(train.getTrainNumber())
                        .customerEmail(booking.getCustomerEmail())
                        .numberOfTickets(booking.getNumberOfTickets())
                        .bookingTime(booking.getBookingTime())
                        .build())
                .toList();
    }

    @Transactional
    public Map<String, String> markTrainAsDelayed(Long trainId, DelayRequest request) {
        Train train = trainRepository.findById(trainId)
                .orElseThrow(() -> new NotFoundException("Train not found."));

        train.setDelayed(true);
        train.setDelayMinutes(request.getDelayMinutes());

        Train savedTrain = trainRepository.save(train);

        List<Booking> bookings = bookingRepository.findByTrainId(trainId);

        for (Booking booking : bookings) {
            emailService.sendDelayNotification(booking.getCustomerEmail(), savedTrain);
        }

        return Map.of(
                "message", "Train marked as delayed. Passengers were notified.",
                "trainNumber", savedTrain.getTrainNumber(),
                "delayMinutes", String.valueOf(savedTrain.getDelayMinutes())
        );
    }
}