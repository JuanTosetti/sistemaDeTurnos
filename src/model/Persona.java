package model;

import java.time.LocalDateTime;
import java.util.Objects;

public abstract class Persona {
	private final Long id;
	private String nombre;
	private String email;
	private String telefono;
	
	public Persona(Long id, String nombre, String email, String telefono) {
		this.id = validarId(id);
		this.nombre = validarNombre(nombre);
		this.email = validarEmail(email);
		this.telefono = validarTelefono(telefono);
	}
	
	//validaciones
		private Long validarId(Long id) {
			Objects.requireNonNull(id, "ID no puede ser nulo");
			if(id <= 0) {
				throw new IllegalArgumentException("ID invalido");
			}
			return id;
		}
		
		private String validarNombre(String nombre) {
			Objects.requireNonNull(nombre, "Nombre no puede ser nulo.");
			if (nombre.isBlank()) {
				throw new IllegalArgumentException("El nombre no puede estar vacio");
			}
			return nombre.trim();
		}
		
		private String validarEmail(String email) {
			Objects .requireNonNull(email, "El email no puede ser nulo");
			if(email.isBlank()) {
				throw new IllegalArgumentException("El email no puede estar vacio");
			}
			return email;
		}
		
		private String validarTelefono(String telefono) {
			Objects .requireNonNull(telefono, "El telefono no puede ser nulo");
			if(telefono.isBlank()) {
				throw new IllegalArgumentException("El telefono no puede estar vacio");
			}
			return telefono;
		}

		public Long getId() {
			return id;
		}
		
		
		
}
