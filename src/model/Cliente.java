package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona{
	private final List<Turno> misTurnos = new ArrayList<>();

	public Cliente(Long id, String nombre, String email, String telefono) {
		super(id, nombre, email, telefono);
	}

	public List<Turno> getMisTurnos() {
		return List.copyOf(misTurnos);
	}
	
	public void agregarTurno(Turno turno) {
		if(turno == null) {
			throw new IllegalArgumentException("No se puede agregar un turno nulo"); 
		}
		
		if(misTurnos.contains(turno)) {
				throw new IllegalArgumentException("Ya se encuentra registrado el turno");
		}
			
		this.misTurnos.add(turno);			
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
	
	public boolean tieneSuperposicion(LocalDateTime nuevoInicio, LocalDateTime nuevoFin, long idExcluir) {
		return this.getMisTurnos().stream()
				.filter(t -> t.getId() != idExcluir)
				.filter(t -> t.getEstado() == EstadoTurno.CONFIRMADO || t.getEstado() == EstadoTurno.PENDIENTE)
				.anyMatch(t -> haySuperposicion(t.getFechaInicio(), 
						t.getFechaFin(), 
						nuevoInicio, 
						nuevoFin));
	}
}
