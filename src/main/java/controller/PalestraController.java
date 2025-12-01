package controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import DTO.PalestraDTO;
import service.PalestraService;

import java.util.List;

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