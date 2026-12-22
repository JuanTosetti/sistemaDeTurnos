package app;

import java.math.BigDecimal;
import java.time.Duration;

import model.Servicio;

public class PruebaServicio {

	public static void main(String[] args) {
//		Crear un servicio llamado "Corte clásico".
//		Asignarle una duración de 30 minutos.
//		Asignarle un precio de 8000.
//		Mostrar por consola su nombre, duración y precio.
//		Intentar modificar el precio a -1000 y comprobar qué sucede.

		
		
		try {
			Servicio servicio01 = new Servicio(1L, "Corte clasico", "", Duration.ofMinutes(30), new BigDecimal("8000"));
			
			System.out.println("Servicio de " +  servicio01.getNombre() + 
					'\n' +"Duracion: "+ servicio01.getDuracion().toMinutes() + " minutos" +
					'\n' + "$" + servicio01.getPrecio());		
			servicio01.setDescripcion(null);
			System.out.println("Descripcion del servicio: " +servicio01.getDescripcion());
			servicio01.setDescripcion("           Corte de cabello clasico");
			System.out.println("Descripcion del servicio:" +servicio01.getDescripcion());
		}
		catch(IllegalArgumentException e) {
			
			System.out.println(e.getMessage());
		}
		
	}	

}
