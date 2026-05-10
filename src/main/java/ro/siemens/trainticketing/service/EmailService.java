package ro.siemens.trainticketing.service;

import org.springframework.stereotype.Service;
import ro.siemens.trainticketing.model.Booking;
import ro.siemens.trainticketing.model.Train;

@Service
public class EmailService {

    public void sendBookingConfirmation(String email, Booking booking) {
        System.out.println("====================================");
        System.out.println("EMAIL SENT TO: " + email);
        System.out.println("Subject: Booking confirmation");
        System.out.println("Your booking was confirmed.");
        System.out.println("Train: " + booking.getTrain().getTrainNumber());
        System.out.println("Tickets: " + booking.getNumberOfTickets());
        System.out.println("====================================");
    }

    public void sendDelayNotification(String email, Train train) {
        System.out.println("====================================");
        System.out.println("EMAIL SENT TO: " + email);
        System.out.println("Subject: Train delay notification");
        System.out.println("Train " + train.getTrainNumber() + " has a delay of "
                + train.getDelayMinutes() + " minutes.");
        System.out.println("====================================");
    }
}