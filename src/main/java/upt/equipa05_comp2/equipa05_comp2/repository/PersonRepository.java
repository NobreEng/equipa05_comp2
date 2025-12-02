package upt.equipa05_comp2.equipa05_comp2.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import upt.equipa05_comp2.equipa05_comp2.model.Person;

public interface PersonRepository extends JpaRepository<Person, Long> 
{
	Optional<Person> findByUsername(String username);
	boolean existsByUsername(String username);
}
