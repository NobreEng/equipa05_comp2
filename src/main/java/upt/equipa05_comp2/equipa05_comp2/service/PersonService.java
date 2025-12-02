package upt.equipa05_comp2.equipa05_comp2.service;

import upt.equipa05_comp2.equipa05_comp2.DTO.PersonDTO;
import upt.equipa05_comp2.equipa05_comp2.Enum.Tipo;
import upt.equipa05_comp2.equipa05_comp2.Enum.Perfil;
import upt.equipa05_comp2.equipa05_comp2.Mapper.PersonMapper;
import upt.equipa05_comp2.equipa05_comp2.model.Person;
import upt.equipa05_comp2.equipa05_comp2.repository.PersonRepository;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) 
    {
        this.personRepository = personRepository;
    }

    
    //Apenas para o admin criar conta
    public PersonDTO criarConta (PersonDTO dto) 
    {
    	// Verifica se o nome existe
    	if (personRepository.existsByUsername(dto.getUsername())) 
        {
    		throw new RuntimeException("O username " +dto.getUsername()+ " já existe");
        }

        // Converte DTO → Entity
        Person pessoa = PersonMapper.toEntity(dto);

        // Guarda no repository
        Person guardar = personRepository.save(pessoa);

        // Converte Entity → DTO para devolver
        return PersonMapper.toDTO(guardar);
    }
    
    // Apenas para o admin eliminar conta
    public void eliminarConta(Long id)
    {
        if (!personRepository.existsById(id)) 
        {
        	throw new RuntimeException("Conta com ID " + id + " não encontrada.");
        }
        
        personRepository.deleteById(id);
    }
    
    // Apenas para o admin trocar tipo 
    public PersonDTO trocarTipo(String username, Tipo tipo) 
    {
    	Person person = personRepository.findByUsername(username)
    			.orElseThrow(() -> new RuntimeException("O username " + username + " não existe"));

        person.setTipo(tipo);
        Person atualizado = personRepository.save(person);
        
        return PersonMapper.toDTO(atualizado);
    }
    
    // Apenas para o admin trocar password de contas 
    public PersonDTO trocarPassword(String username, String novaPassword) 
    {
        Person person = personRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("O username " + username + " não existe"));

        person.setPassword(novaPassword);
        Person atualizado = personRepository.save(person);
        
        return PersonMapper.toDTO(atualizado);
    }

    // Apenas para o admin ver todas as contas
    public List<PersonDTO> listarPerson() 
    {
        List<Person> persons = personRepository.findAll();
        return persons.stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }

    //para qualquer utilizador dar login
    public PersonDTO login(String username, String password)
    {

        Person person = personRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Username ou password incorretos"));

        if (!person.getPassword().equals(password)) {
            throw new RuntimeException("Username ou password incorretos");
        }

        return PersonMapper.toDTO(person);
    }

    //apenas para criar o admin 1 vez
    public PersonDTO criarAdmin()
    {
        if (personRepository.existsByUsername("Admin"))
        {
            throw new RuntimeException("Admin já existe.");
        }

        // Cria o Admin
        Person admin = new Person();
        admin.setUsername("Admin");
        admin.setPassword("12345");
        admin.setPerfil(Perfil.Admin);
        admin.setTipo(Tipo.Ativo);

        Person guardado = personRepository.save(admin);
        return PersonMapper.toDTO(guardado);
    }
    
}
