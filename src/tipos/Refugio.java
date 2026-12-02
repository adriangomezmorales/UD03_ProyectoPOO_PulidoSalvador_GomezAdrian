package tipos;

import java.util.ArrayList;
import java.util.List;

public class Refugio {

	private String nombre;
	private List<Mascota> mascotas;

	public Refugio(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre no puede estar vacio");
		}
		this.nombre = nombre;
		this.mascotas = new ArrayList<>();  // La lista es privada y se crea vacia, solo cambia con agregar y eliminarPorId

	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		if (nombre == null || nombre.isBlank()) {
	        throw new IllegalArgumentException("El nombre no puede estar vacio");
	    }
		this.nombre = nombre;
	}

	public List<Mascota> getMascotas() {
		return new ArrayList<>(mascotas); // Devuelve copia de la lista para que no se pueda modificar la lista interna 
	}

	// Agregar mascota
	// No admite null ni ids repetidos,devuelve true si se ha añadido
	
	public Boolean agregar(Mascota mascota) {
		if (mascota == null || buscarPorId(mascota.getId()) != null) {
			return false;
		}
		mascotas.add(mascota);
		return true;
	}
	
		
	// Devuelve mascota encontrada o null si no existe
	
		public Mascota buscarPorId(String id) {
			for (Mascota m : mascotas) {
				if (m.getId().equals(id)) {
					return m;
				}
			}
			return null;
		}
	
		// Devuelve true si la mascota existe y se ha eliminado, false si no estaba
		
		public Boolean eliminarPorId(String mascota) {
			Mascota m = buscarPorId(mascota);
			if (m == null) {
				return false;
			}
			return mascotas.remove(m);
		}

		public Integer contarElementos() {
			return mascotas.size();
		}
		
		// Filtrar por tipo
		
		//Obtener mascota mas pesada
		
		// calcular media de peso
		
		// Contar mascotas disponibles
		
		// @Override 
		
}
