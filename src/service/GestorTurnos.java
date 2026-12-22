package service;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import model.Turno;
import model.Cliente;
import model.EstadoTurno;
import model.HorarioLaboral;
import model.Servicio;
import model.Profesional;


public class GestorTurnos {
	private final List<Turno> turnos = new ArrayList<>();

	public List<Turno> getTurnos() {
		return List.copyOf(turnos);
	}
	
	public Turno crearTurno(
			Long id, LocalDateTime fechaInicio, Cliente cliente,
		    Profesional profesional, Servicio servicio) {
		
		Objects.requireNonNull(cliente, "El cliente es obligatorio");
		Objects.requireNonNull(profesional, "El profesional es obligatorio");
		Objects.requireNonNull(servicio, "El servicio es obligatorio");
		Objects.requireNonNull(fechaInicio, "La fecha es obligatoria");
		
		LocalDateTime fechaFin = fechaInicio.plus(servicio.getDuracion());
		
		if(!dentroDelHorario(profesional.getHorarios(), fechaInicio, fechaFin)) {
			throw new IllegalStateException("El turno esta fuera del horario del profesional");
		}
		if(profesionalTieneSuperposicion(profesional, fechaInicio, fechaFin)) {
			throw new IllegalStateException("Profesional no disponible en este horario");
		}
		if (clienteTieneSuperposicion(cliente, fechaInicio, fechaFin )) {
			throw new IllegalStateException("El cliente ya tiene un turno en este horario");
		}
		
		Turno turno = new Turno(id,fechaInicio,EstadoTurno.PENDIENTE,cliente,servicio,profesional);
		turnos.add(turno);
		cliente.agregarTurno(turno);
		servicio.agregarTurno(turno);
		profesional.agregarTurno(turno);
		return turno;
			
		
	}
	
	
	private boolean profesionalTieneSuperposicion(Profesional profesional, LocalDateTime nuevoInicio,
				LocalDateTime nuevoFin) {
			return profesional.getTurnos().stream()
					.filter(t -> t.getEstado() != EstadoTurno.CANCELADO)
					.anyMatch(t -> haySuperposicion(t.getFechaInicio(), t.getFechaFin(), nuevoInicio, nuevoFin));
			
		}
	
	//fix
	private boolean clienteTieneSuperposicion(Cliente cliente, LocalDateTime nuevoInicio, LocalDateTime nuevoFin) {
		return true;
	}
	
	private boolean dentroDelHorario(List<HorarioLaboral> horarios, LocalDateTime inicioTurno, LocalDateTime finTurno) {
		
		//comprobar que para el dia de la semana esta dentro de 
		DayOfWeek dia = inicioTurno.getDayOfWeek();
		LocalTime horaInicio = inicioTurno.toLocalTime();
		LocalTime horaFin = finTurno.toLocalTime(); //se supone que un turno termina el mismo dia
		
		return  horarios.stream()
				.filter(h -> h.getDiaDeLaSemana() == dia)
				.anyMatch(h -> !horaInicio.isBefore(h.getHoraDeInicio()) && !horaInicio.isAfter(h.getHoraDeCierre())
						&& horaFin.isAfter(h.getHoraDeInicio()) && horaFin.isBefore(h.getHoraDeCierre()));
		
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
	
	public List<Turno> obtenerTurnosDeUnCliente(long idBuscado) {
		return turnos.stream().
				filter(t -> t.getCliente().getId() == idBuscado)
				.toList();	
	}
	
	public List<Turno> obtenerTurnosDeUnProfesional(long idBuscado){
		return turnos.stream()
				.filter(t -> t.getProfesional().getId() == idBuscado)
				.toList();
	}
	
	public List<Turno> obtenerTurnosPorFecha(LocalDate fecha){
		return turnos.stream()
				.filter(t -> t.getFechaInicio().toLocalDate().isEqual(fecha))
				.toList();
	}
	
	public List<Turno> obtenerTurnosActivos(LocalDate fecha){
		return obtenerTurnosPorFecha(fecha).stream()
				.filter(t -> t.getEstado() != EstadoTurno.CANCELADO && t.getEstado() != EstadoTurno.COMPLETADO)
				.toList();
	}
	
	public void modificarTurno(long idTurno, LocalDateTime nuevoHorario) {
		Turno turno = buscarPorId(idTurno);
		
		LocalDateTime nuevoFin = nuevoHorario.plus(turno.getServicio().getDuracion());
		//verificar que el cliente no tenga otro turno
		if (!profesionalTieneSuperposicion(turno.getProfesional(), nuevoHorario, nuevoFin) &&
				!clienteTieneSuperposicion(turno.getCliente(), nuevoHorario, nuevoFin) &&
				dentroDelHorario(turno.getProfesional().getHorarios(), nuevoHorario, nuevoFin)) {
			turno.modificarFecha(nuevoHorario);			
		}
		else {
			new IllegalStateException("No se pudo realizar el cambio de turno");
		}
		
	}
}
