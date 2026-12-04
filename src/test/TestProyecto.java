package test;

// Proyecto realizado por Salvador Pulido y Adrian Gomez

/*
 * He elegido el tema de las mascotas de un refugio. La clase Mascota guarda
 * los datos de cada animal y su id no se puede cambiar. La clase Refugio tiene
 * la lista de mascotas y permite gestionarlas. Una mascota se puede adoptar
 * con el metodo adoptar, que comprueba que la fecha sea correcta.
 */

import java.time.LocalDate;
import java.util.List;
import tipos.Mascota;
import tipos.Refugio;
import tipos.Tipos;

public class TestProyecto {

	public static void main(String[] argumentos) {
		LocalDate hoy = LocalDate.now();

		// P1: Creo un refugio y seis mascotas con ids distintos, pesos variados y varios tipos.
		// Al imprimirlas se ve su informacion y que al principio ninguna esta adoptada.
		System.out.println("*** P1: Crear el refugio y seis mascotas ***");
		Refugio refugio = new Refugio("Nervion");

		Mascota m1 = new Mascota("M1", "Rayo", Tipos.MAMIFERO, 1.50, hoy.minusMonths(6));
		Mascota m2 = new Mascota("M2", "Nube", Tipos.MAMIFERO, 2.00, hoy.minusMonths(5));
		Mascota m3 = new Mascota("M3", "Pipo", Tipos.AVE, 0.25, hoy.minusMonths(4));
		Mascota m4 = new Mascota("M4", "Nene", Tipos.REPTIL, 3.00, hoy.minusMonths(3));
		Mascota m5 = new Mascota("M5", "Axolito", Tipos.ANFIBIO, 0.10, hoy.minusMonths(2));
		Mascota m6 = new Mascota("M6", "Sapi", Tipos.ANFIBIO, 0.25, hoy.minusMonths(1));

		System.out.println(m1);
		System.out.println(m2);
		System.out.println(m3);
		System.out.println(m4);
		System.out.println(m5);
		System.out.println(m6);

		// P2: Las seis altas tienen que devolver true. El id repetido y el valor nulo
		// devuelven false, asi que el refugio se queda con las mismas seis mascotas.
		// Al final imprimo la lista completa para comprobarlo.
		System.out.println("\n*** P2: Agregar, rechazar id repetido y valores nulos ***");
		System.out.println("Agregar M1: " + refugio.agregar(m1));
		System.out.println("Agregar M2: " + refugio.agregar(m2));
		System.out.println("Agregar M3: " + refugio.agregar(m3));
		System.out.println("Agregar M4: " + refugio.agregar(m4));
		System.out.println("Agregar M5: " + refugio.agregar(m5));
		System.out.println("Agregar M6: " + refugio.agregar(m6));

		Mascota repetida = new Mascota("M1", "Popi", Tipos.AVE, 1.0, hoy.minusMonths(2));
		System.out.println("Agregar id repetido: " + refugio.agregar(repetida));
		System.out.println("Agregar valor nulo: " + refugio.agregar(null));
		System.out.println("Mascotas guardadas: " + refugio.contarElementos());
		System.out.println("Contenido del refugio:\n" + refugio);

		// P3: M3 existe y se muestra. M95 no esta en la lista, por eso sale
		// "no encontrada" en vez de intentar usar un resultado nulo.
		System.out.println("\n*** P3: Buscar un id existente y uno inexistente ***");
		Mascota encontrada = refugio.buscarPorId("M3");
		System.out.println("Buscar M3: " + (encontrada == null ? "no encontrada" : encontrada));
		Mascota noExiste = refugio.buscarPorId("M95");
		System.out.println("Buscar M95: " + (noExiste == null ? "no encontrada" : noExiste));

		// P4: La primera baja de M4 devuelve true y la segunda false.
		// Despues de quitarla tienen que quedar cinco mascotas.
		System.out.println("\n*** P4: Eliminar y volver a intentar ***");
		System.out.println("Eliminar M4: " + refugio.eliminarPorId("M4"));
		System.out.println("Eliminar M4 otra vez: " + refugio.eliminarPorId("M4"));
		System.out.println("Quedan " + refugio.contarElementos() + " mascotas.");

		// P5: El filtro encuentra los dos anfibios. No hay peces, asi que ese
		// filtro devuelve una lista vacia. El total del refugio sigue siendo cinco.
		System.out.println("\n*** P5: Filtrar con coincidencias y sin ellas ***");
		List<Mascota> anfibios = refugio.filtrarPorTipo(Tipos.ANFIBIO);
		System.out.println("Anfibios encontrados: " + anfibios.size());
		for (Mascota mascota : anfibios) {
			System.out.println(mascota);
		}
		List<Mascota> peces = refugio.filtrarPorTipo(Tipos.PEZ);
		System.out.println("Peces encontrados: " + peces.size());
		System.out.println("Mascotas en el refugio: " + refugio.contarElementos());

		// P6: M4 ya se elimino, por eso la mas pesada es Nube, con 2 kg.
		// La media de las cinco mascotas es 0.82 kg y las cinco siguen disponibles.
		// En un refugio vacio, el maximo sale null y los otros dos resultados son 0.
		System.out.println("\n*** P6: Mayor peso, media y operacion propia ***");
		Mascota masPesada = refugio.obtenerMascotaMasPesada();
		System.out.println("Mascota mas pesada: " + masPesada);
		System.out.println("Peso medio: " + refugio.calcularPesoMedio() + " kg");
		System.out.println("Mascotas disponibles: " + refugio.contarMascotasDisponibles());

		Refugio refugioVacio = new Refugio("Vacio");
		System.out.println("Resultados con el refugio vacio:");
		System.out.println("Mascota mas pesada: " + refugioVacio.obtenerMascotaMasPesada());
		System.out.println("Peso medio: " + refugioVacio.calcularPesoMedio());
		System.out.println("Mascotas disponibles: " + refugioVacio.contarMascotasDisponibles());

		// P7: Adopto a Pipo con la fecha de ayer. Deberia pasar de false a true
		// y quedar cuatro mascotas disponibles. La fecha exacta cambia cada dia.
		System.out.println("\n*** P7: Registrar adopcion y comprobar validaciones ***");
		System.out.println("Pipo adoptada antes: " + m3.estaAdoptada());
		m3.adoptar(hoy.minusDays(1));
		System.out.println("Pipo adoptada despues: " + m3.estaAdoptada());
		System.out.println("Fecha de adopcion: " + m3.getFechaAdopcion());
		System.out.println("Disponibles ahora: " + refugio.contarMascotasDisponibles());

		// Un peso negativo no es valido, asi que setPeso debe lanzar el error
		// y el catch muestra el mensaje en vez de parar el programa.
		try {
			m1.setPeso(-2.0);
			System.out.println("No se ha detectado el peso invalido.");
		} catch (IllegalArgumentException e) {
			System.out.println("Peso invalido rechazado: " + e.getMessage());
		}

		// Tampoco se puede adoptar dos veces a la misma mascota. Este segundo
		// intento debe caer en el catch y avisar de que ya estaba adoptada.
		try {
			m3.adoptar(hoy);
			System.out.println("No se ha detectado que Pipo ya estaba adoptada.");
		} catch (IllegalArgumentException e) {
			System.out.println("Segunda adopcion rechazada: " + e.getMessage());
		}
	}
}
