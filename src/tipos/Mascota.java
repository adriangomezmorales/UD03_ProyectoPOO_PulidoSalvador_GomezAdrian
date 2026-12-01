package tipos;

import java.time.LocalDate;

public class Mascota {

	private final String id; // El Id con final no se puede cambiar, se asigna en el constructor y va sin setter
							
	private String nombre;
	private Tipos tipo; // Clase enum
	private Double peso; // Dato numerico para hacer las operaciones
	private final LocalDate fechaEntrada;
	private LocalDate fechaAdopcion;

	// Constructor con validacion de datos

	public Mascota(String id, String nombre, Tipos tipo, Double peso, LocalDate fechaEntrada) {

		if (id == null || id.isBlank()) {
			throw new IllegalArgumentException("El id no puede estar vacio");
		}
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre no puede estar vacio");
		}
		if (tipo == null) {
			throw new IllegalArgumentException("El tipo no puede estar vacio");
		}

		if (peso == null || peso <= 0) {
			throw new IllegalArgumentException("El peso no puede estar vacio o ser menor o igual a 0");
		}

		if (fechaEntrada == null || fechaEntrada.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("La Fecha de entrada no puede estar vacia ni anterior a entrada");
		}
		
		
		this.id = id;
		this.nombre = nombre;
		this.tipo = tipo;
		this.peso = peso;
		this.fechaEntrada = fechaEntrada;
		this.fechaAdopcion = null;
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

	public Tipos getTipo() {
		return tipo;
	}

	public void setTipo(Tipos tipo) {
		if (tipo == null) {
	        throw new IllegalArgumentException("El tipo no puede estar vacio");
	    }
		this.tipo = tipo;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		if (peso == null || peso <= 0) {
	        throw new IllegalArgumentException("El peso no puede estar vacio ni ser menor o igual que 0");
	    }
		this.peso = peso;
	}

	public LocalDate getFechaAdopcion() {
		return fechaAdopcion;
	}

	public String getId() {
		return id;
	}

	public LocalDate getFechaEntrada() {
		return fechaEntrada;
	}
	
	// Operacion con Valor calculado sale de la fecha de adopción
	
	public Boolean estaAdoptada() {
	    return fechaAdopcion != null;
	}
	
	// Adoptar mascota: no vale una fecha anterior al ingreso ni adoptarla dos veces
	
	public void adoptar(LocalDate fecha) {
	    if (fecha == null || fecha.isBefore(fechaEntrada)) {
	        throw new IllegalArgumentException("La fecha no puede ser null ni anterior a la adopcion");
	    }
	    if (fechaAdopcion != null) {
	        throw new IllegalArgumentException("La mascota ya esta adoptada");
	    }
	    this.fechaAdopcion = fecha;
	}
	
	

	@Override
	public String toString() {
		return "Mascota [id=" + id + ", nombre=" + nombre + ", tipo=" + tipo + ", peso=" + peso + ", fechaEntrada="
				+ fechaEntrada + ", fechaAdopcion=" + fechaAdopcion + "]";
	}

}