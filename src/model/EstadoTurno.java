package model;

public enum EstadoTurno {
	PENDIENTE,
	CONFIRMADO,
	CANCELADO,
	COMPLETADO;
	
	public boolean trancisionPermitida(EstadoTurno nuevoEstado) {
	
		if(this == EstadoTurno.PENDIENTE) {
			return (nuevoEstado == EstadoTurno.CONFIRMADO || nuevoEstado == EstadoTurno.CANCELADO);
		}
		if(this == EstadoTurno.CONFIRMADO) {
			return (nuevoEstado == EstadoTurno.CANCELADO || nuevoEstado == EstadoTurno.COMPLETADO);
		}
		return false;
	}
	
}

