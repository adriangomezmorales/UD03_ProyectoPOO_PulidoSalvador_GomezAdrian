package testProyecto;

import java.time.LocalDate;

import tipos.Mascota;
import tipos.Refugio;
import tipos.Tipos;


public class TestProyecto {
	
	public static void main(String[] args) {
		
		// P1: crear la contenedora y los objetos
		
		System.out.println("===== P1: Contenedora y Objetos ======");
		
		// Hay tipos repetidos (dos MAMIFEROS y dos ANFIBIOS) para que las operaciones tengan sentido
		
		Refugio refugio = new Refugio("Nervion");
		
		Mascota m1 = new Mascota("M1", "Rayo", Tipos.MAMIFERO, 1.50, LocalDate.of(2026, 1, 1));
		Mascota m2 = new Mascota("M2", "Nube", Tipos.MAMIFERO, 2.00, LocalDate.of(2026, 2, 2));
		Mascota m3 = new Mascota("M3", "Pipo", Tipos.AVE, 0.25, LocalDate.of(2026, 3, 3));
		Mascota m4 = new Mascota("M4", "Nene", Tipos.REPTIL, 3.00, LocalDate.of(2026, 4, 4));
		Mascota m5 = new Mascota("M5", "Axolito", Tipos.ANFIBIO, 0.10, LocalDate.of(2026, 5, 5));
		Mascota m6 = new Mascota("M6", "Sapi", Tipos.ANFIBIO, 0.25, LocalDate.of(2026, 6, 6));
		
		System.out.println(m1);
		System.out.println(m2);
		System.out.println(m3);
		System.out.println(m4);
		System.out.println(m5);
		System.out.println(m6);
		System.out.println();

		System.out.println("===== P2: Agregar Mascotas =====\n");

		
		refugio.agregar(m1);
		refugio.agregar(m2);
		refugio.agregar(m3);
		refugio.agregar(m4);
		refugio.agregar(m5);
		refugio.agregar(m6);
		
	}
}
