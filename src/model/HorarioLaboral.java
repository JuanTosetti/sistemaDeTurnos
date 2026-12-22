package model;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class HorarioLaboral {
	private DayOfWeek diaDeLaSemana;
	private LocalTime horaDeInicio;
	private LocalTime horaDeCierre;
	
	
	public HorarioLaboral(DayOfWeek diaDeLaSemana, LocalTime horaDeInicio, LocalTime horaDeCierre) {
		this.diaDeLaSemana = diaDeLaSemana;
		this.horaDeInicio = horaDeInicio;
		this.horaDeCierre = horaDeCierre;
	}
	public DayOfWeek getDiaDeLaSemana() {
		return diaDeLaSemana;
	}
	public LocalTime getHoraDeInicio() {
		return horaDeInicio;
	}
	public LocalTime getHoraDeCierre() {
		return horaDeCierre;
	}
	
	
}
