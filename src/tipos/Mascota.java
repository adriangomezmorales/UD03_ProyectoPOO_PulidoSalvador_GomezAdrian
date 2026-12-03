package tipos;

import java.time.LocalDate;

public class Mascota {

	private final String id;
	private String nombre;
	private Tipos tipo;
	private double peso;
	private final LocalDate fechaEntrada;
	private LocalDate fechaAdopcion;

	public Mascota(String id, String nombre, Tipos tipo, double peso, LocalDate fechaEntrada) {
		if (id == null || id.isBlank()) {
			throw new IllegalArgumentException("El id no puede estar vacio.");
		}
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre no puede estar vacio.");
		}
		if (tipo == null) {
			throw new IllegalArgumentException("El tipo no puede faltar.");
		}
		validarPeso(peso);
		if (fechaEntrada == null || fechaEntrada.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("La fecha de entrada es obligatoria y no puede ser futura.");
		}

		this.id = id;
		this.nombre = nombre;
		this.tipo = tipo;
		this.peso = peso;
		this.fechaEntrada = fechaEntrada;
		this.fechaAdopcion = null;
	}

	public String getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre no puede estar vacio.");
		}
		this.nombre = nombre;
	}

	public Tipos getTipo() {
		return tipo;
	}

	public void setTipo(Tipos tipo) {
		if (tipo == null) {
			throw new IllegalArgumentException("El tipo no puede faltar.");
		}
		this.tipo = tipo;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		validarPeso(peso);
		this.peso = peso;
	}

	public LocalDate getFechaEntrada() {
		return fechaEntrada;
	}

	public LocalDate getFechaAdopcion() {
		return fechaAdopcion;
	}

	// Devuelve verdadero cuando ya se ha registrado la adopcion.
	public boolean estaAdoptada() {
		return fechaAdopcion != null;
	}

	// Registra una adopcion una sola vez y con una fecha coherente.
	public void adoptar(LocalDate fecha) {
		if (fecha == null || fecha.isBefore(fechaEntrada) || fecha.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException(
					"La fecha de adopcion debe estar entre la entrada al refugio y la fecha actual.");
		}
		if (estaAdoptada()) {
			throw new IllegalArgumentException("La mascota ya esta adoptada.");
		}
		fechaAdopcion = fecha;
	}

	private void validarPeso(double peso) {
		if (!Double.isFinite(peso) || peso <= 0) {
			throw new IllegalArgumentException("El peso debe ser un numero mayor que cero.");
		}
	}

	@Override
	public String toString() {
		return "Mascota{id='" + id + "', nombre='" + nombre + "', tipo=" + tipo
				+ ", peso=" + peso + " kg, entrada=" + fechaEntrada
				+ ", adoptada=" + estaAdoptada() + "}";
	}
}
