package ro.siemens.trainticketing.repository;

import ro.siemens.trainticketing.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByTrainId(Long trainId);

    @Query("SELECT COALESCE(SUM(b.numberOfTickets), 0) FROM Booking b WHERE b.train.id = :trainId")
    int countBookedTicketsForTrain(Long trainId);
}