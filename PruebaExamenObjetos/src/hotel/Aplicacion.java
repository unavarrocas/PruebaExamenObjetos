package hotel;

import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Aplicacion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Habitacion> listaHabitaciones = new ArrayList<Habitacion>();
		Scanner sc = new Scanner(System.in);
		
		File file = new File("C:\\Users\\1AWA-14\\git\\PruebaExamenObjetos\\PruebaExamenObjetos\\src\\hotel\\habitaciones.txt");
		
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
		
		for (HabitacionVip vip : listaHabitacionesVip) {
			
			System.out.println(vip);
			
		}
		
		HotelVip hotel1 = new HotelVip();
		HotelVip hotel2 = new HotelVip();
		
		hotel1.setNombre("Hotel VIP 1");
		hotel2.setNombre("Hotel VIP 2");
		
		hotel1.añadirHabitacion(newHabVip1);
		hotel1.añadirHabitacion(newHabVip2);
		
		hotel2.añadirHabitacion(newHabVip3);
		
		System.out.println("Hoteles VIP:");
		
		System.out.println(hotel1);
		System.out.println(hotel2);
		
		int nHabModif = 0;
		boolean existe = false;
		
		System.out.println("Introduzca el número de habitación cuyo nº de ocupantes desea modificar: ");
		nHabModif = Integer.parseInt(sc.nextLine());
		
		for (Habitacion habitacion : listaHabitaciones) {
			
			if (habitacion.getNumHabitacion() == nHabModif) {
				
				existe = true;
				break;
				
			}
			
		}
		
		if (!existe) {
			
			System.out.println("El número de habitación introducido no existe.");
			
		} else {
			
			int newNumIntegrantes = 0;
			
			System.out.println("Introduzca el nuevo nº de ocupantes: ");
			newNumIntegrantes = Integer.parseInt(sc.nextLine());
			
			if (newNumIntegrantes <= 4 && newNumIntegrantes >= 1) {
				
				for (Habitacion habitacion : listaHabitaciones) {
					
					if (habitacion.getNumHabitacion() == nHabModif) {
						
						habitacion.setNumOcupantes(newNumIntegrantes);
						break;
						
					}
					
				}
				
				System.out.println(listaHabitaciones);
				
			} else {
				
				System.out.println("El número de ocupantes introducido no es correcto.");
				
			}
			
		}
		
		sc.close();
		
		try {
			
			PrintWriter pw = new PrintWriter(file);
			
			
			
			pw.close();
			
		} catch (Exception e) {
			
			System.out.println("Ha habido un error en la escritura del fichero: " + e.getMessage());
			
		}
		
		

	}

}
