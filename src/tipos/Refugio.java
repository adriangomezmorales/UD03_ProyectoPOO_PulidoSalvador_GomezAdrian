package tipos;

import java.util.List;

public class Refugio {
	
	private String nombre;
	private List<Mascota> mascotas;
	
	
	public Refugio(String nombre, List<Mascota> mascotas) {
		
		this.nombre = nombre;
		this.mascotas = mascotas;
		
				
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public List<Mascota> getMascotas() {
		return mascotas;
	}
	public void setMascotas(List<Mascota> mascotas) {
		this.mascotas = mascotas;
	}
	
	

	
	
	
}
