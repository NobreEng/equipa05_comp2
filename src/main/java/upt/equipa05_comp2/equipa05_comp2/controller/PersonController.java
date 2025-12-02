package upt.equipa05_comp2.equipa05_comp2.controller;

import upt.equipa05_comp2.equipa05_comp2.DTO.PersonDTO;
import upt.equipa05_comp2.equipa05_comp2.Enum.Tipo;
import upt.equipa05_comp2.equipa05_comp2.service.PersonService;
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

    //dar login
    @PostMapping("/login")
    public PersonDTO login(@RequestBody Map<String, String> credentials)
    {
        String username = credentials.get("username");
        String password = credentials.get("password");
        return personService.login(username, password);
    }

    //criar admin
    @PostMapping("/admin")
    public PersonDTO criarAdmin()
    {
        return personService.criarAdmin();
    }
}
