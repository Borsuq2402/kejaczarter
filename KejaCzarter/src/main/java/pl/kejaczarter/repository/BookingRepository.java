package pl.kejaczarter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.kejaczarter.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
