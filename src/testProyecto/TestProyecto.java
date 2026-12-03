package testProyecto;

import java.time.LocalDate;

import java.util.List;

import tipos.Mascota;
import tipos.Refugio;
import tipos.Tipos;


public class TestProyecto {
	
	public static void main(String[] args) {
		
		// P1: crear la contenedora y los objetos
		
		System.out.println("===== P1: Contenedora y Objetos ======\n");
		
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

		
		System.out.println("Agregar m1: " + refugio.agregar(m1)); // true
		System.out.println("Agregar m2: " + refugio.agregar(m2)); // true
		System.out.println("Agregar m3: " + refugio.agregar(m3)); // true
		System.out.println("Agregar m4: " + refugio.agregar(m4)); // true
		System.out.println("Agregar m5: " + refugio.agregar(m5)); // true
		System.out.println("Agregar m6: " + refugio.agregar(m6)); // true

		Mascota repetida = new Mascota("M1", "Popi", Tipos.AVE, 1.0, LocalDate.of(2026, 1, 1));
		
		System.out.println("Agregar id repetido: " + refugio.agregar(repetida)); // false
		System.out.println("Agregar null: " + refugio.agregar(null));            // false
		System.out.println("Total de mascotas: " + refugio.contarElementos());   // 6
		System.out.println();
		
		System.out.println("===== P3: Buscar Mascotas =====\n");
		
		Mascota encontrada = refugio.buscarPorId("M3");
		System.out.println("Buscar M3: " + (encontrada != null ? encontrada : "no encontrado"));
		Mascota noExiste = refugio.buscarPorId("M95");
		System.out.println("Buscar M95: " + (noExiste != null ? noExiste : "no encontrado"));
		System.out.println();
		
		System.out.println("===== P4: Eliminar, intentar eliminar el mismo y mostrar resultado =====\n");
		System.out.println("Eliminar M4: " + refugio.eliminarPorId("M4"));
		System.out.println("Eliminar otra vez: " + refugio.eliminarPorId("M4"));	
		System.out.println("Quedan: " + refugio.contarElementos() + " mascotas.");
		System.out.println();
		
		System.out.println("====== P5: Casos con coincidencias y sin coincidencias. ======");
		
		List<Mascota> anfibio = refugio.filtrarPorTipo(Tipos.ANFIBIO);
		System.out.println("Anfibios: (" + anfibio.size() + ")");
		for (Mascota m : anfibio) {
		System.out.println(" " + m);
		}
		
		List<Mascota> pez = refugio.filtrarPorTipo(Tipos.PEZ);
		System.out.println("Peces: " + pez.size() + " (sin coincidencias) ");
		System.out.println("Total mascotas: " + refugio.contarElementos());		
		System.out.println();
		
		System.out.println("===== P6: Calculos Mayor valor, media y Operacion especifica. Repeticion contenedora vacia. ======\n");
		Mascota masPesada = refugio.obtenerMascotaMasPesada();
		System.out.println("Mascota mas pesada: " + (masPesada != null ? masPesada : "No hay mascotas"));
		System.out.println("Peso medio: " + refugio.calcularPesoMedio());
		System.out.println("Mascotas disponibles: " + refugio.contarMascotasDisponibles());
		System.out.println();
		
		// Refugio vacio
		
		Refugio refugioVacio = new Refugio("Vacio");
		Mascota masPesadaVacio = refugioVacio.obtenerMascotaMasPesada();
		System.out.println("Mascota mas pesada: " + (masPesadaVacio != null ? masPesadaVacio : "No hay mascotas"));
		System.out.println("Peso medio: " + refugioVacio.calcularPesoMedio());
		System.out.println("Mascotas disponibles: " + refugioVacio.contarMascotasDisponibles());
		System.out.println();
		
		System.out.println("====== P7: Adoptar y validaciones =====");
		System.out.println("Pipo adoptada antes: " + m3.estaAdoptada());
		m3.adoptar(LocalDate.of(2026,  10, 1));
		System.out.println("Pipo adoptada despues: " + m3.estaAdoptada());
		System.out.println("Disponibles ahora: " + refugio.contarMascotasDisponibles());
		
		try {
			m1.adoptar(LocalDate.of(2025, 1, 1));
			System.out.println("No se ha lanzado el error esperado");
		} catch (IllegalArgumentException e) {
			System.out.println("Error esperado: " + e.getMessage());
		}
			
			try {
				m3.adoptar(LocalDate.of(2026, 11, 1));
				System.out.println("No se ha lanzado el error esperado.");
			} catch (IllegalArgumentException e){
				System.out.println("Error esperado: " + e.getMessage());
				
			}
		}
	
	}
	
	

