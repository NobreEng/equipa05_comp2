package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import model.Evento;
import java.util.List;
import java.util.Optional;

public interface EventoRepository extends JpaRepository<Evento, Long> {
    @Override
    Optional<Evento> findById(Long aLong);

    List<Evento> findByPromotorId(Long promotorId);
}
