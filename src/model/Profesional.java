package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Profesional extends Persona{
	private final List<Turno> turnos = new ArrayList<>();
	private final List<HorarioLaboral> horarios = new ArrayList<>();
	
	public Profesional(Long id, String nombre, String email, String telefono) {
		super(id, nombre, email, telefono);
	}

	public List<Turno> getTurnos() {
		return List.copyOf(turnos);
	}

	public List<HorarioLaboral> getHorarios() {
		return List.copyOf(horarios);
	}
	
	public void agregarTurno(Turno turno) {
		if(turno == null) {
			throw new IllegalArgumentException("No se puede agregar un turno nulo"); 
		}
		
		if(turnos.contains(turno)) {
				throw new IllegalArgumentException("Ya se encuentra registrado el turno");
		}
			
		this.turnos.add(turno);			
		
	}
	
	public void agregarHorario(HorarioLaboral horario) {
		horarios.add(horario);
	}
	
	private boolean haySuperposicion(
			LocalDateTime inicioA,
		    LocalDateTime finA,
		    LocalDateTime inicioB,
		    LocalDateTime finB) {
		
		return inicioA.isBefore(finB) && inicioB.isBefore(finA) ;
	}
	
	public boolean tieneSuperposicion(LocalDateTime nuevoInicio, LocalDateTime nuevoFin) {
		return tieneSuperposicion(nuevoInicio, nuevoFin, -1);
	}
	
	public boolean tieneSuperposicion(LocalDateTime nuevoInicio, LocalDateTime nuevoFin, long idExluido) {
		return turnos.stream()
				.filter(t -> t.getId() != idExluido)
				.filter(t -> t.getEstado() == EstadoTurno.CONFIRMADO || t.getEstado() == EstadoTurno.PENDIENTE)
				.anyMatch(t -> haySuperposicion(t.getFechaInicio(), 
						t.getFechaFin(), 
						nuevoInicio, 
						nuevoFin));
	}
	
}
