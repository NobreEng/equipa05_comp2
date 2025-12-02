package upt.equipa05_comp2.equipa05_comp2.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import upt.equipa05_comp2.equipa05_comp2.DTO.PalestraDTO;
import upt.equipa05_comp2.equipa05_comp2.service.PalestraService;

@RestController
@RequestMapping("/palestras") // Endpoint específico: http://localhost:8080/palestras
public class PalestraController {

    private final PalestraService palestraService;

    // inicializacao do service
    public PalestraController(PalestraService palestraService) {
        this.palestraService = palestraService;
    }

    // cria palestra
    @PostMapping
    public ResponseEntity<PalestraDTO> criar(@RequestBody PalestraDTO dto) {
        PalestraDTO novaPalestra = palestraService.criarPalestra(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaPalestra);
    }

}