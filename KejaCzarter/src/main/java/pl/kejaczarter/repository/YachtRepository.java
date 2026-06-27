package pl.kejaczarter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.kejaczarter.model.Yacht;

public interface YachtRepository extends JpaRepository<Yacht, Long> {
}
