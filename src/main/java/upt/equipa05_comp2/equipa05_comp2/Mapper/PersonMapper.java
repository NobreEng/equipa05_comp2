package upt.equipa05_comp2.equipa05_comp2.Mapper;

import upt.equipa05_comp2.equipa05_comp2.DTO.PersonDTO;
import upt.equipa05_comp2.equipa05_comp2.model.Person;

public class PersonMapper 
{
	// ENTITY → DTO
	public static PersonDTO toDTO (Person person)
	{
		return new PersonDTO(
                person.getId(),
                person.getUsername(),
                person.getPassword(),
                person.getPerfil(),
                person.getTipo());
	}
	
	// DTO → ENTITY
	public static Person toEntity(PersonDTO dto)
	{
	    if (dto == null) 
	    {
	        return null;
	    }
	    
	    Person p = new Person();

	    if (dto.getId() != null) 
	    {
	        p.setId(dto.getId());
	    }

	    p.setUsername(dto.getUsername());
	    p.setPassword(dto.getPassword());
	    p.setPerfil(dto.getPerfil());
	    p.setTipo(dto.getTipo());

	    return p;
	}

}
