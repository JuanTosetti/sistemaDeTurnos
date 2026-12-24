package service;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import model.*;


public class GestorTurnos {
	private final List<Turno> turnos = new ArrayList<>();
	private long siguienteID = 1;

	public List<Turno> getTurnos() {
		return List.copyOf(turnos);
	}
	
	public Turno crearTurno(LocalDateTime fechaInicio, Cliente cliente,
		    Profesional profesional, Servicio servicio) {
		
		Objects.requireNonNull(cliente, "El cliente es obligatorio");
		Objects.requireNonNull(profesional, "El profesional es obligatorio");
		Objects.requireNonNull(servicio, "El servicio es obligatorio");
		Objects.requireNonNull(fechaInicio, "La fecha es obligatoria");
		
		if (fechaInicio.isBefore(LocalDateTime.now())) {
			throw new IllegalArgumentException("No se puede reservar un turno en el pasado");
		}
		
		LocalDateTime fechaFin = fechaInicio.plus(servicio.getDuracion());
		
		if(!profesional.dentroDelHorario(fechaInicio, fechaFin)) {
			throw new IllegalStateException("El turno esta fuera del horario del profesional");
		}
		if (profesional.tieneSuperposicion(fechaInicio, fechaFin)) {
			throw new IllegalStateException("Profesional no disponible en este horario");
		}
		if (cliente.tieneSuperposicion(fechaInicio, fechaFin )) {
			throw new IllegalStateException("El cliente ya tiene un turno en este horario");
		}
		
		Turno turno = new Turno(siguienteID,fechaInicio,EstadoTurno.PENDIENTE,cliente,servicio,profesional);
		siguienteID ++;
		turnos.add(turno);
		cliente.agregarTurno(turno);
		servicio.agregarTurno(turno);
		profesional.agregarTurno(turno);
		return turno;
	}

	
	
	private Turno buscarPorId(long idBuscado) {
		return turnos.stream().filter(t -> t.getId() == idBuscado)
				.findFirst().orElseThrow(() -> new IllegalArgumentException("No existe el turno buscado"));
	}
	
	public void cancelarTurno(long idBuscado) {
		Turno turno = buscarPorId(idBuscado);
		
		turno.cambiarEstado(EstadoTurno.CANCELADO);
	}
	
	public void confirmarTurno(long idBuscado) {
		Turno turno = buscarPorId(idBuscado);
		turno.cambiarEstado(EstadoTurno.CONFIRMADO);
	}
	
	public void completarTurno(long idBuscado) {
		Turno turno = buscarPorId(idBuscado);
		turno.cambiarEstado(EstadoTurno.COMPLETADO);
	}
	
	public List<Turno> obtenerTurnosDeUnCliente(Cliente cliente) {
		Objects.requireNonNull(cliente, "El cliente es obligatorio");
		return cliente.getMisTurnos();
	}
	
	public List<Turno> obtenerTurnosDeUnProfesional(Profesional profesional){
		Objects.requireNonNull(profesional, "El profesional es obligatorio");
		return profesional.getTurnos();
	}
	
	public List<Turno> obtenerTurnosPorFecha(LocalDate fecha){
		return turnos.stream()
				.filter(t -> t.esDeFecha(fecha))
				.toList();
	}
	
	public List<Turno> obtenerTurnosActivos(LocalDate fecha){
		return obtenerTurnosPorFecha(fecha).stream()
				.filter(t -> t.turnoActivo())
				.toList();
	}
	
	public void modificarTurno(Long idTurno, LocalDateTime nuevoHorario ) {
		Objects.requireNonNull(nuevoHorario, "La nueva fecha es obligatoria");
		
		if (nuevoHorario.isBefore(LocalDateTime.now())) {
			throw new IllegalArgumentException("No se puede modificar un turno con fecha pasada");
		}
		
		Turno turno = buscarPorId(idTurno);
		Profesional profesional = turno.getProfesional();
		Cliente cliente = turno.getCliente();
		LocalDateTime nuevoFin = nuevoHorario.plus(turno.getServicio().getDuracion());
		
		
		if (!profesional.tieneSuperposicion(nuevoHorario, nuevoFin, idTurno) &&
				!cliente.tieneSuperposicion(nuevoHorario, nuevoFin, idTurno) &&
				profesional.dentroDelHorario(nuevoHorario, nuevoFin) &&
				turno.turnoActivo()){
			turno.modificarFecha(nuevoHorario);			
		}
		else {
			throw new IllegalStateException("No se pudo realizar el cambio de turno");
		}
		
	}
}
