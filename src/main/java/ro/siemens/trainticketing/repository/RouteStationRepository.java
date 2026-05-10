package ro.siemens.trainticketing.repository;

import ro.siemens.trainticketing.model.RouteStation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteStationRepository extends JpaRepository<RouteStation, Long> {
}