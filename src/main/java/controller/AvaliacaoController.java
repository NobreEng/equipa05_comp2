package controller;


import model.Avaliacao;
import org.springframework.web.bind.annotation.*;
import service.AvaliacaoService;

import java.util.List;

@RestController
@RequestMapping("/avaliacao")
public class AvaliacaoController
{
    private final AvaliacaoService avaliacaoService;

    // Injeção do serviço via construtor
    public AvaliacaoController(AvaliacaoService avaliacaoService) {
        this.avaliacaoService = avaliacaoService;
    }

    // GET http://localhost:8080/avaliacao
    @GetMapping
    public List<Avaliacao> getAll() {
        return avaliacaoService.getAllAvaliacao();
    }

    // GET http://localhost:8080/avaliacao/1
    @GetMapping("/{id}")
    public Avaliacao getById(@PathVariable Long id) {
        return avaliacaoService.getAvaliacao(id);
    }

    // POST http://localhost:8080/avaliacao
    @PostMapping
    public Avaliacao create(@RequestBody Avaliacao a) {
        return avaliacaoService.createAvaliacao(a);
    }

    // DELETE http://localhost:8080/avaliacao/1
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        avaliacaoService.deleteAvaliacao(id);
    }
}
