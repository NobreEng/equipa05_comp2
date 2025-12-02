package upt.equipa05_comp2.equipa05_comp2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upt.equipa05_comp2.equipa05_comp2.model.Evento;
import java.util.List;
import java.util.Optional;

public interface EventoRepository extends JpaRepository<Evento, Long> {
    @Override
    Optional<Evento> findById(Long aLong);

    List<Evento> findByPromotorId(Long promotorId);
}
