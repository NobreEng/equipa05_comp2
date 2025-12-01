package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import model.Palestra;

public interface PalestraRepository extends JpaRepository<Palestra, Long> {
}
