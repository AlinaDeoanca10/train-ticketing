package ro.siemens.trainticketing.repository;

import ro.siemens.trainticketing.model.Route;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteRepository extends JpaRepository<Route, Long> {
}