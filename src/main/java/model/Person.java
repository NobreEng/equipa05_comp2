package model;

import Enum.Tipo;
import jakarta.persistence.*;
import Enum.Perfil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table (name ="person")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "person_type",
discriminatorType = DiscriminatorType.STRING, length = 20)
public class Person {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="person_id")
	private long id;
	
	@Column(nullable=false,unique=true,length=50)
	private String username;
	
	@Column(nullable=false,length=25)
	private String password;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	private Perfil perfil;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	private Tipo tipo;

	
}
