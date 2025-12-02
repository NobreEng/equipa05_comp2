package upt.equipa05_comp2.equipa05_comp2.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import upt.equipa05_comp2.equipa05_comp2.DTO.PalestraDTO;
import upt.equipa05_comp2.equipa05_comp2.Mapper.PalestraMapper;
import upt.equipa05_comp2.equipa05_comp2.model.Palestra;
import upt.equipa05_comp2.equipa05_comp2.model.Person;
import upt.equipa05_comp2.equipa05_comp2.repository.PalestraRepository;
import upt.equipa05_comp2.equipa05_comp2.repository.ParticipanteRepository;
import upt.equipa05_comp2.equipa05_comp2.repository.PersonRepository;

import java.util.List;

@Service
public class PalestraService {

    private final PalestraRepository palestraRepository;
    private final PersonRepository personRepository;
    private final ParticipanteRepository participanteRepository;
    // Precisas de ter o PalestraMapper criado no package Mapper
    // Assumo que ele tem o método estático ou componente toEntity e toDTO

    public PalestraService(PalestraRepository palestraRepository,
                           PersonRepository personRepository,
                           ParticipanteRepository participanteRepository) {
        this.palestraRepository = palestraRepository;
        this.personRepository = personRepository;
        this.participanteRepository = participanteRepository;
    }

    public List<PalestraDTO> listarTodasPalestras() {
        return palestraRepository.findAll().stream()
                .map(PalestraMapper::toDTO)
                .toList();
    }

    @Transactional
    public PalestraDTO criarPalestra(PalestraDTO dto) {
        // Converte DTO específico para Entidade Palestra
        Palestra palestra = PalestraMapper.toEntity(dto);

        if (dto.getPromotorId() != null) {
            Person promotor = personRepository.findById(dto.getPromotorId())
                    .orElseThrow(() -> new RuntimeException("Promotor não encontrado"));
            palestra.setPromotor(promotor);
        }

        /*if (dto.getParticipanteId() != null) {
            Participante p = participanteRepository.findById(dto.getParticipanteId())
                    .orElseThrow(() -> new RuntimeException("Participante não encontrado"));
            palestra.setParticipante(p);
        }*/

        Palestra salva = palestraRepository.save(palestra);
        return PalestraMapper.toDTO(salva);
    }

}
