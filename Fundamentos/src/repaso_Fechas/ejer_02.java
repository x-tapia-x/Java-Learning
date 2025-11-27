package repaso_Fechas;

import java.time.LocalDate;

public class ejer_02 {
	public static void main(String[] args) {
		
		LocalDate fecha = LocalDate.of(2025, 11, 23);
        LocalDate nuevaFecha = fecha.plusDays(10);
        System.out.println(nuevaFecha);
        
	}
}
