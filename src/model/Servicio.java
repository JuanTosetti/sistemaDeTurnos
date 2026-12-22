package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.math.BigDecimal;
import java.time.Duration;

public class Servicio {
	private final Long id;
	private String nombre;
	private String descripcion;
	private Duration duracion;
	private BigDecimal precio;
	private final List<Turno> turnosDelServicio = new ArrayList<>();
	
	public Servicio(Long id, String nombre, String descripcion, Duration duracion, BigDecimal precio) {
		this.id = validarId(id);
		this.nombre = validarNombre(nombre);
		this.descripcion = validarDescripcion(descripcion);
		this.duracion = validarDuracion(duracion);
		this.precio = validarPrecio(precio);
	}
	
	public Long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public Duration getDuracion() {
		return duracion;
	}

	public BigDecimal getPrecio() {
		return precio;
	}
	
	public List<Turno> getTurnosDelServicio(){
		return List.copyOf(turnosDelServicio);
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
	
	private String validarDescripcion(String descripcion) {
		if(descripcion == null) {
			return "";
		}else {
			return descripcion.trim();
		}
	}
	
	private Duration validarDuracion(Duration duracion) {
		Objects.requireNonNull(duracion, "La duracion no puede ser nula");
		if(duracion.isZero() || duracion.isNegative()) {
			throw new IllegalArgumentException("La duracion debe ser mayor a cero");
		}
		return duracion;
	}
	
	private BigDecimal validarPrecio(BigDecimal precio) {
		Objects.requireNonNull(precio, "El precio no puede ser nulo");
		if(precio.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("El precio no puede ser negativo");
		}
		if(precio.scale()> 2) {
			throw new IllegalArgumentException("El precio no puede tener mas de 2 decimales");
		}
		return precio;
	}

	public void setNombre(String nombre) {
		this.nombre = validarNombre(nombre);
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = validarDescripcion(descripcion);
	}

	public void setDuracion(Duration duracion) {
		this.duracion = validarDuracion(duracion);
	}

	public void setPrecio(BigDecimal precio) {
		this.precio = validarPrecio(precio);
	}
	
	
	public void agregarTurno(Turno turno) {
		if(turno == null) {
			throw new IllegalArgumentException("No se puede agregar un turno nulo"); 
		}
		
		if(turnosDelServicio.contains(turno)) {
				throw new IllegalArgumentException("Ya se encuentra registrado el turno");
		}
			
		this.turnosDelServicio.add(turno);			
		
	}
	
	
}
