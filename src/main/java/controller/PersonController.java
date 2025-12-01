package controller;

import DTO.PersonDTO;
import Enum.Tipo;
import service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/persons")
public class PersonController 
{

    private final PersonService personService;

    public PersonController(PersonService personService) 
    {
        this.personService = personService;
    }

    // Obter todos os persons
    @GetMapping
    public List<PersonDTO> getAll() 
    {
        return personService.listarPerson();
    }

    // Criar Conta
    @PostMapping
    public PersonDTO create(@RequestBody PersonDTO dto)
    {
        return personService.criarConta(dto);
    }

    // Eliminar Conta
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) 
    {
        personService.eliminarConta(id);
    }

    // Mudar Tipo
    @PatchMapping("/{username}/tipo")
    public PersonDTO changeTipo(@PathVariable String username, @RequestBody Map<String, Tipo> body) 
    {
        Tipo tipo = body.get("tipo");
        return personService.trocarTipo(username, tipo);
    }

    // Mudar password
    @PatchMapping("/{username}/password")
    public PersonDTO changePassword(@PathVariable String username, @RequestBody Map<String, String> body) 
    {
        String novaPassword = body.get("novaPassword");
        return personService.trocarPassword(username, novaPassword);
    }
}