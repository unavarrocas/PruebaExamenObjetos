package hotel;

public class Habitacion {
	
	private int numHabitacion;
	private int numOcupantes;
	private int precioPersona;
	
	// CONSTRUCTORES
	
	public Habitacion () {
		
	}
	
	public Habitacion(int numHabitacion, int numOcupantes, int precioPersona) {
		
		this.numHabitacion = numHabitacion;
		this.numOcupantes = numOcupantes;
		this.precioPersona = precioPersona;
		
	}
	
	// GETTERS Y SETTERS

	public int getNumHabitacion() {
		return numHabitacion;
	}

	public void setNumHabitacion(int numHabitacion) {
		this.numHabitacion = numHabitacion;
	}

	public int getNumOcupantes() {
		return numOcupantes;
	}

	public void setNumOcupantes(int numOcupantes) {
		this.numOcupantes = numOcupantes;
	}

	public int getPrecioPersona() {
		return precioPersona;
	}

	public void setPrecioPersona(int precioPersona) {
		this.precioPersona = precioPersona;
	}
	
	// toString

	@Override
	public String toString() {
		return "Habitacion [numHabitacion=" + numHabitacion + ", numOcupantes=" + numOcupantes + ", precioPersona=" + precioPersona + ", Precio habitacion=" + obtenerPrecioHabitacion() + "]";
	}
	
	// METODOS
	
	public double obtenerPrecioHabitacion () {
		
		return numOcupantes * precioPersona;
		
	}
	
	

}
