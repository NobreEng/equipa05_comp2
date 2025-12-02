package upt.equipa05_comp2.equipa05_comp2.service;

import org.springframework.stereotype.Service;
import upt.equipa05_comp2.equipa05_comp2.repository.AvaliacaoRepository;
import upt.equipa05_comp2.equipa05_comp2.model.Avaliacao;

import java.util.List;


@Service
public class AvaliacaoService
{

    private final AvaliacaoRepository avaliacaoRepository;

    public AvaliacaoService(AvaliacaoRepository avaliacaoRepository)
    {
        this.avaliacaoRepository = avaliacaoRepository;
    }

    public List<Avaliacao> getAllAvaliacao()
    {
        return avaliacaoRepository.findAll();
    }

    public Avaliacao getAvaliacao(Long id)
    {
        return avaliacaoRepository.findById(id).orElse(null);
    }

    public Avaliacao createAvaliacao(Avaliacao avaliacao)
    {
        return avaliacaoRepository.save(avaliacao);
    }


    public void deleteAvaliacao(Long id)
    {
        avaliacaoRepository.deleteById(id);
    }
}