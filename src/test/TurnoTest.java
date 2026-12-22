package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Cliente;
import model.EstadoTurno;
import model.Profesional;
import model.Servicio;
import model.Turno;

public class TurnoTest {
	private Turno turno;
	private LocalDateTime inicio, fin;
	
	private Cliente cliente;
    private Profesional profesional;
    private Servicio servicio;
	
	@BeforeEach
	void setUp() {
		cliente = new Cliente(1L, "Juan", "juan@email.com", "1122334455");
		profesional = new Profesional(1L, "Carlos", "carlos@email.com", "1199887766");
		servicio = new Servicio(
	            1L,
	            "Corte de cabello",
	            "Corte tradicional",
	            Duration.ofMinutes(30),
	            new BigDecimal("5000.00")
	        );
		
		
		LocalDateTime inicio = LocalDateTime.of(LocalDate.of(2026, 12, 10), LocalTime.of(10, 0));
		turno = new Turno(1L, inicio, EstadoTurno.PENDIENTE, cliente, servicio, profesional);
	}
	
	@Test
	void pendientePuedeConfirmarse() {
		turno.cambiarEstado(EstadoTurno.CONFIRMADO);
		
		assertEquals(EstadoTurno.CONFIRMADO, turno.getEstado());
	}
	
	@Test
	void confirmadoPuedeCancelarse() {
		turno.cambiarEstado(EstadoTurno.CONFIRMADO);
		turno.cambiarEstado(EstadoTurno.CANCELADO);
		
		assertEquals(EstadoTurno.CANCELADO, turno.getEstado());
	}
	
	@Test
	void CanceladoNoPuedeConfirmarse() {
		turno.cambiarEstado(EstadoTurno.CANCELADO);
		
		IllegalStateException ex = assertThrows(
				IllegalStateException.class,
				() -> turno.cambiarEstado(EstadoTurno.CONFIRMADO)
				);
		
		
		assertEquals("No es posible cambiar a este estado", ex.getMessage());
		
	}

}
