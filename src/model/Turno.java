package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class Turno {
	private final Long id;
	private LocalDateTime fechaInicio;
	private LocalDateTime fechaFin;
	private EstadoTurno estado;
	
	private final Cliente cliente;
	private final Servicio servicio;
	private final Profesional profesional;
	
	public Turno(Long id, LocalDateTime fechaInicio, EstadoTurno estado, Cliente cliente,
			Servicio servicio, Profesional profesional) {
		this.cliente = validarCliente(cliente);
		this.servicio = validarServicio(servicio);
		this.profesional = validarProfesional(profesional);
		this.id = validarId(id);
		this.fechaInicio = validarFechaInicio(fechaInicio);
		this.fechaFin = this.fechaInicio.plus(this.servicio.getDuracion());
		this.estado = validarEstado(estado);
	}
	
	//validaciones
		private Long validarId(Long id) {
			Objects.requireNonNull(id, "ID no puede ser nulo");
			if(id <= 0) {
				throw new IllegalArgumentException("ID invalido");
			}
			return id;
		}
		
		private LocalDateTime validarFechaInicio(LocalDateTime fechaInicio) {
			Objects.requireNonNull(fechaInicio, "La fecha no puede ser nulo");
			 return fechaInicio;
		}
		
		private Cliente validarCliente(Cliente cliente) {
			Objects.requireNonNull(cliente, "El cliente no puede ser nulo");
			 return cliente;
		}
		
		private Profesional validarProfesional(Profesional profesional) {
			Objects.requireNonNull(profesional, "El profesional no puede ser nulo");
			 return profesional;
		}
		
		private Servicio validarServicio(Servicio servicio) {
			Objects.requireNonNull(servicio, "El servicio no puede ser nulo");
			 return servicio;
		}
		
		private EstadoTurno validarEstado(EstadoTurno estado) {
			Objects.requireNonNull(estado, "El estado no puede ser nulo");
			return estado;
		}

		public Long getId() {
			return id;
		}

		public LocalDateTime getFechaInicio() {
			return fechaInicio;
		}

		public LocalDateTime getFechaFin() {
			return fechaFin;
		}

		public EstadoTurno getEstado() {
			return estado;
		}

		public Cliente getCliente() {
			return cliente;
		}

		public Servicio getServicio() {
			return servicio;
		}

		public Profesional getProfesional() {
			return profesional;
		}
		

		@Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (o == null || getClass() != o.getClass()) return false;
	        Turno turno = (Turno) o;
	        return Objects.equals(id, turno.id);
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(id);
	    }
	    
	    public void cambiarEstado(EstadoTurno nuevoEstado) {
	    	Objects.requireNonNull(nuevoEstado, "El nuevo estado no puede ser nulo");
	    	if(estado.trancisionPermitida(nuevoEstado)) {
	    		this.estado = nuevoEstado;
	    	}
	    	else {
	    		throw new IllegalStateException("No es posible cambiar a este estado");
	    	}
	    }
	    
	    
	    public void modificarFecha(LocalDateTime nuevaFecha) {
	    	if(this.estado != EstadoTurno.CANCELADO && this.estado != EstadoTurno.COMPLETADO) {	    		
	    		this.fechaInicio = validarFechaInicio(nuevaFecha);
	    		this.fechaFin = this.fechaInicio.plus(this.servicio.getDuracion());
	    	}
	    	else {
	    		throw new IllegalStateException("No es posible modificar la fecha de este turno"); 
	    	}
	    }
	    
	    public boolean esDeFecha(LocalDate fecha) {
	    	return fechaInicio.toLocalDate().equals(fecha);
	    }
	    
	    public boolean turnoActivo() {
	    	return this.getEstado() == EstadoTurno.CONFIRMADO || this.getEstado() == EstadoTurno.PENDIENTE;
	    }
	    
	    
}
