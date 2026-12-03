package tipos;

import java.util.ArrayList;
import java.util.List;

public class Refugio {

	private String nombre;
	private final List<Mascota> mascotas;

	public Refugio(String nombre) {
		validarNombre(nombre);
		this.nombre = nombre;
		this.mascotas = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		validarNombre(nombre);
		this.nombre = nombre;
	}

	// Devuelve una copia de la lista 
	public List<Mascota> getMascotas() {
		return new ArrayList<>(mascotas);
	}

	// Agrega la mascota si no falta y su id no esta registrado
	public boolean agregar(Mascota mascota) {
		if (mascota == null || buscarPorId(mascota.getId()) != null) {
			return false;
		}
		mascotas.add(mascota);
		return true;
	}

	// Busca una mascota por id y devuelve null si no existe
	public Mascota buscarPorId(String id) {
		for (Mascota mascota : mascotas) {
			if (mascota.getId().equals(id)) {
				return mascota;
			}
		}
		return null;
	}

	// Elimina la mascota con ese id y devuelve si se encontro 
	public boolean eliminarPorId(String id) {
		Mascota mascota = buscarPorId(id);
		if (mascota == null) {
			return false;
		}
		return mascotas.remove(mascota);
	}

	public int contarElementos() {
		return mascotas.size();
	}

	// Devuelve una lista nueva con las mascotas del tipo indicado.
	public List<Mascota> filtrarPorTipo(Tipos tipo) {
		List<Mascota> resultado = new ArrayList<>();
		for (Mascota mascota : mascotas) {
			if (mascota.getTipo() == tipo) {
				resultado.add(mascota);
			}
		}
		return resultado;
	}

	// Devuelve la mascota de mayor peso o ningun resultado si el refugio esta vacio.
	public Mascota obtenerMascotaMasPesada() {
		Mascota masPesada = null;
		for (Mascota mascota : mascotas) {
			if (masPesada == null || mascota.getPeso() > masPesada.getPeso()) {
				masPesada = mascota;
			}
		}
		return masPesada;
	}

	// Calcula el peso medio; devuelve 0.0 si no hay mascotas.
	public double calcularPesoMedio() {
		if (mascotas.isEmpty()) {
			return 0.0;
		}

		double sumaPesos = 0.0;
		for (Mascota mascota : mascotas) {
			sumaPesos += mascota.getPeso();
		}
		return sumaPesos / mascotas.size();
	}

	// Cuenta las mascotas que todavia no han sido adoptadas.
	public int contarMascotasDisponibles() {
		int disponibles = 0;
		for (Mascota mascota : mascotas) {
			if (!mascota.estaAdoptada()) {
				disponibles++;
			}
		}
		return disponibles;
	}

	private void validarNombre(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre del refugio es obligatorio.");
		}
	}

	@Override
	public String toString() {
		StringBuilder texto = new StringBuilder("Refugio: ").append(nombre);
		for (Mascota mascota : mascotas) {
			texto.append("\n").append(mascota);
		}
		return texto.toString();
	}
}
