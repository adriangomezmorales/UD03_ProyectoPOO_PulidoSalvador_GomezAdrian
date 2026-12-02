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
		
		public Boolean eliminarPorId(String id) {
			Mascota m = buscarPorId(id);
			if (m == null) {
				return false;
			}
			return mascotas.remove(m);
		}
		
		//Devuelve el numero de mascotas

		public Integer contarElementos() {
			return mascotas.size();
		}
		
		// Filtrar por tipo
		
		public List<Mascota> filtrarPorTipo(Tipos tipo) {
			List<Mascota> res = new ArrayList<>();
			for (Mascota m : mascotas) {
				if (m.getTipo() == tipo) {
					res.add(m);

				}

			}
			return res;
		}
		
		//Obtener mascota mas pesada
		
		public Mascota obtenerMascotaMasPesada() {
			Mascota masPesada = null;
			for (Mascota m : mascotas) {
				if (masPesada == null || m.getPeso().compareTo(masPesada.getPeso()) > 0) {
					masPesada = m;
				}
			}
			return masPesada;
		}
		
		// calcular media de peso, si no hay mascotas devuelve 0.0 para no dividir por 0
		
		public Double calcularPesoMedio() {
		    if (mascotas.isEmpty()) {
		        return 0.0;
		    }
		    Double suma = 0.0;
		    for (Mascota m : mascotas) {
		        suma += m.getPeso();
		    }
		    return suma / mascotas.size();
		}
		
		// Contar mascotas disponibles
		
		public Integer contarMascotasDisponibles() {
		    Integer contador = 0;
		    for (Mascota m : mascotas) {
		        if (!m.estaAdoptada()) {
		            contador++;
		        }
		    }
		    return contador;
		}

		@Override
		public String toString() {
	        StringBuilder texto = new StringBuilder(nombre);
	        for (Mascota m : mascotas) {
	            texto.append("\n").append(m);
	        }
	        return texto.toString();
	    }
		
		
}
