package service;

import DTO.PersonDTO;
import Enum.Tipo;
import Mapper.PersonMapper;
import model.Person;
import repository.PersonRepository;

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
    
    public List<PersonDTO> listarPerson() 
    {
        List<Person> persons = personRepository.findAll();
        return persons.stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }
    
}
