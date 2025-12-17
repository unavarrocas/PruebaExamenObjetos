package hotel;

import java.util.ArrayList;

public class HotelVip {
	
	private String nombre;
	private ArrayList<HabitacionVip> listaHabVip;
	
	// CONSTRUCTOR
	
	public HotelVip () {
		
	}
	
	// GETTERS Y SETTERS

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	// toString
	
	@Override
	public String toString() {
		return "HotelVip [nombre=" + nombre + ", listaHabVip=" + listaHabVip + "]";
	}

	// METODOS
	
	public void añadirHabitacion (ArrayList<HabitacionVip> listaHabVip, HabitacionVip habitacion) {
		
		listaHabVip.add(habitacion);
		
	}
	
}
