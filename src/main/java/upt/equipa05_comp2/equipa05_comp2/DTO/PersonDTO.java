package upt.equipa05_comp2.equipa05_comp2.DTO;

import upt.equipa05_comp2.equipa05_comp2.Enum.Perfil;
import upt.equipa05_comp2.equipa05_comp2.Enum.Tipo;

public class PersonDTO 
{
	private Long id;
	private String username;
	private String password;
	private Perfil perfil;
	private Tipo tipo;
	/**
	 * 
	 */
	public PersonDTO() {
	}
	
	/**
	 * @param id
	 * @param username
	 * @param password
	 * @param perfil
	 * @param tipo
	 */
	public PersonDTO(Long id, String username, String password, Perfil perfil, Tipo tipo) {
		this.id = id;
		this.username = username;
		this.password = password;
		this.perfil = perfil;
		this.tipo = tipo;
	}

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * @param username the username to set
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * @return the perfil
	 */
	public Perfil getPerfil() {
		return perfil;
	}

	/**
	 * @param perfil the perfil to set
	 */
	public void setPerfil(Perfil perfil) {
		this.perfil = perfil;
	}

	/**
	 * @return the tipo
	 */
	public Tipo getTipo() {
		return tipo;
	}

	/**
	 * @param tipo the tipo to set
	 */
	public void setTipo(Tipo tipo) {
		this.tipo = tipo;
	}
	
	
	
}
