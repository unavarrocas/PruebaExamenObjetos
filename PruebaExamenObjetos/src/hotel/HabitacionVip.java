package hotel;

public class HabitacionVip extends Habitacion {
	
	private double suplementoVip;

	// CONSTRUCTORES
	
	public HabitacionVip () {
		
	}

	public HabitacionVip(int numHabitacion, int numOcupantes, int precioPersona,double suplementoVip) {
		super(numHabitacion, numOcupantes, precioPersona);
		// TODO Auto-generated constructor stub
		
		this.suplementoVip = suplementoVip;
		
	}

	// GETTERS Y SETTERS
	
	public double getSuplementoVip() {
		return suplementoVip;
	}

	public void setSuplementoVip(double suplementoVip) {
		this.suplementoVip = suplementoVip;
	}

	// toString
	
	@Override
	public String toString() {
		return "Habitacion [numHabitacion=" + getNumHabitacion() + ", numOcupantes=" + getNumOcupantes() + ", precioPersona=" + getPrecioPersona() + ", Precio habitacion VIP=" + obtenerPrecioHabitacion() + "]";
	}
	
	// METODOS
	
	@Override
	public double obtenerPrecioHabitacion () {
		
		return getNumOcupantes() * getPrecioPersona() + suplementoVip;
		
	}
	
	
	
	
	
	
	
	
	

}
