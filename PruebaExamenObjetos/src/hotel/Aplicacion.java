package hotel;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Aplicacion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Habitacion> listaHabitaciones = new ArrayList<Habitacion>();
		
		File file = new File("C:\\Users\\1AWA-14\\eclipse-workspace\\PruebaExamenObjetos\\src\\hotel\\habitaciones.txt");
		
		try {
			
			Scanner scFile = new Scanner(file);
			
			scFile.nextLine();
			
			while (scFile.hasNextLine()) {
				
				String[] valores;
				valores = scFile.nextLine().split(":");
				
				Habitacion newHab = new Habitacion(Integer.parseInt(valores[0]),Integer.parseInt(valores[1]),Integer.parseInt(valores[2]));
				
				listaHabitaciones.add(newHab);
				
			}
			
			scFile.close();
			
		} catch (Exception e) {
			
			System.out.println("Ha habido un error en la lectura de fichero: " + e.getMessage());
			
		}
		
		System.out.println("Habitaciones: ");
		

		
		for (Habitacion habitacion : listaHabitaciones) {
			
			System.out.println(habitacion);
			
		}
		
		System.out.println("Habitaciones VIP: ");
		
		ArrayList<HabitacionVip> listaHabitacionesVip = new ArrayList<HabitacionVip>();
		
		HabitacionVip newHabVip1 = new HabitacionVip(801,3,52,100);
		HabitacionVip newHabVip2 = new HabitacionVip(802,1,48,100);
		HabitacionVip newHabVip3 = new HabitacionVip(803,2,40,100);
		
		listaHabitacionesVip.add(newHabVip1);
		listaHabitacionesVip.add(newHabVip2);
		listaHabitacionesVip.add(newHabVip3);
		
		for (int i = 0;i < listaHabitacionesVip.size();i++) {
			
			System.out.println(listaHabitacionesVip.get(i));
			
		}

	}

}
