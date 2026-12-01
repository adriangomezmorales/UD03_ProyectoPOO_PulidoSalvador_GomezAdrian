package tipos;

import java.time.LocalDate;

public class Mascota {
	
	private final String id; // El Id con final no se puede cambiar, se asigna en el constructor y va sin setter
	private String nombre;
	private Tipos tipo; //Clase enum
	private Double peso; // Dato numerico para hacer las operaciones
	private final LocalDate fechaEntrada;
	private LocalDate fechaAdopcion;
	
	// Constructor con validacion de datos
	
	public Mascota(String id, String nombre, Tipos tipo, Double peso, LocalDate fechaEntrada, LocalDate fechaAdopcion) {
	
		if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede estar vacío");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo no puede ser null");
        }
        
        if (peso == null || peso <= 0) {
        		throw new IllegalArgumentException("El peso no puede estar vacio o ser menor o igual a 0");
		}
        
        if (fechaEntrada == null || fechaEntrada.isAfter(LocalDate.now())) {
        	throw new IllegalArgumentException("La Fecha de entrada no puede estar vacia");
		}
		
		this.id = id;
		this.nombre = nombre;
		this.tipo = tipo;
		this.peso = peso;
		this.fechaEntrada = fechaEntrada;
		this.fechaAdopcion = fechaAdopcion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Tipos getTipo() {
		return tipo;
	}

	public void setTipo(Tipos tipo) {
		this.tipo = tipo;
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = peso;
	}

	public LocalDate getFechaAdopcion() {
		return fechaAdopcion;
	}

	public void setFechaAdopcion(LocalDate fechaAdopcion) {
		this.fechaAdopcion = fechaAdopcion;
	}

	public String getId() {
		return id;
	}

	public LocalDate getFechaEntrada() {
		return fechaEntrada;
	}

	@Override
	public String toString() {
		return "Mascota [id=" + id + ", nombre=" + nombre + ", tipo=" + tipo + ", peso=" + peso + ", fechaEntrada="
				+ fechaEntrada + ", fechaAdopcion=" + fechaAdopcion + "]";
	}
	
	
		
	

}