package hotel;

import java.util.ArrayList;

public class HotelVip {
	
	private String nombre;
	private ArrayList<HabitacionVip> listaHabVip = new ArrayList<HabitacionVip>();
	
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
		
		String habitacionesVip = "";
		
		for (int i = 0;i < listaHabVip.size();i++) {
			
			if (i == listaHabVip.size() - 1) {
				
				habitacionesVip += listaHabVip.get(i).toString();
				
			} else {
				
				habitacionesVip += listaHabVip.get(i).toString() + ", ";
				
			}
				
		}
		
		return "HotelVip [nombre=" + nombre + ", listaHabVip=" + habitacionesVip + "]";
	}

	// METODOS
	
	public void añadirHabitacion (HabitacionVip habitacion) {
		
		listaHabVip.add(habitacion);
		
	}
	
}
