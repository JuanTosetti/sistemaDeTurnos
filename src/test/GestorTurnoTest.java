package test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.*;
import service.GestorTurnos;

class GestorTurnosTest {

    private GestorTurnos gestor;
    private Cliente cliente, cliente2;
    private Profesional profesional, profesional2;
    private Servicio servicio, servicio2;

    @BeforeEach
    void setUp() {
        gestor = new GestorTurnos();

        cliente = new Cliente(1L, "Juan", "juan@email.com", "1122334455");
        cliente2 = new Cliente(2L, "Juan", "juan@email.com", "1122334455");

        profesional = new Profesional(1L, "Carlos", "carlos@email.com", "1199887766");
        profesional2= new Profesional(2L, "Marcos", "marcos@email.com", "1199887766");

        servicio = new Servicio(
            1L,
            "Corte de cabello",
            "Corte tradicional",
            Duration.ofMinutes(30),
            new BigDecimal("5000.00")
        );
        
        servicio2 = new Servicio(
                2L,
                "Corte de cabello largo",
                "Corte tradicional",
                Duration.ofMinutes(60),
                new BigDecimal("5000.00")
            );
        
        profesional2.agregarHorario(new HorarioLaboral(DayOfWeek.MONDAY,LocalTime.of(9, 0),LocalTime.of(18, 0)));
        profesional.agregarHorario(new HorarioLaboral(DayOfWeek.MONDAY,LocalTime.of(9, 0),LocalTime.of(18, 0)));
    }
    
    
    @Test
    void turnoDentroDelHorarioALas9() {
    	Turno turno = gestor.crearTurno(1L, LocalDateTime.of(2026,12,7,9,0), cliente, profesional, servicio);
    	assertNotNull(turno);
    }
    
    @Test 
    void turnoDentroDelHorarioAlas5(){
    	Turno turno = gestor.crearTurno(2L, LocalDateTime.of(2026,12,7,17,0), cliente, profesional, servicio);
    	assertNotNull(turno);
    }
    
    @Test
    void turnoFueraDelHorario() {
    	IllegalStateException ex = assertThrows(IllegalStateException.class, 
    			() -> gestor.crearTurno(3L, LocalDateTime.of(2026,12,7,17,30), cliente, profesional, servicio2)
    			);
    	
    	assertEquals("El turno esta fuera del horario del profesional", ex.getMessage());
    }
    
    @Test
    void turnoFueraDelHorarioSemanal() {
    	IllegalStateException ex = assertThrows(IllegalStateException.class, 
    			() -> gestor.crearTurno(4L, LocalDateTime.of(2026,12,5,9,30), cliente, profesional, servicio2)
    			);
    	
    	assertEquals("El turno esta fuera del horario del profesional", ex.getMessage());
    }
    
    @Test
    void reservaEnMismoHorario() {
    	gestor.crearTurno(1L, LocalDateTime.of(2026,12,7,9,0), cliente, profesional, servicio);
    	
    	
    	IllegalStateException ex = assertThrows(IllegalStateException.class, 
    			() -> gestor.crearTurno(2L, LocalDateTime.of(2026,12,7,9,10), cliente2, profesional, servicio));
    	
    	assertEquals("Profesional no disponible en este horario", ex.getMessage());
    }
    
    @Test
    void clienteNoPuedeTenerDosTurnosSimultaneos() {
    	gestor.crearTurno(1L, LocalDateTime.of(2026,12,7,9,0), cliente, profesional, servicio);
    	IllegalStateException ex = assertThrows(IllegalStateException.class,
    			() -> gestor.crearTurno(2L, LocalDateTime.of(2026,12,7,9,0), cliente, profesional2, servicio2));
    	
    	assertEquals("El cliente ya tiene un turno en este horario", ex.getMessage());
    }
    
    @Test
    void turnoCanceladoLiberaDisponibilidad() {
    	Turno turno = gestor.crearTurno(1L, LocalDateTime.of(2026,12,7,10,0), cliente, profesional, servicio);
    	turno.setEstado(EstadoTurno.CANCELADO);
    	Turno turnoNuevo = gestor.crearTurno(2L, LocalDateTime.of(2026,12,7,10,10), cliente, profesional, servicio);
    	assertNotNull(turnoNuevo);
    }
    
    @Test
    void turnosConsecutivosPermitidos() {
    	Turno t1 = gestor.crearTurno(1L, LocalDateTime.of(2026,12,7,10,0), cliente, profesional, servicio);
    	Turno t2 = gestor.crearTurno(2L, LocalDateTime.of(2026,12,7,10,30), cliente, profesional, servicio);
    	assertNotNull(t1);
    	assertNotNull(t2);    	
    }
    
}