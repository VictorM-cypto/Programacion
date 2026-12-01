package Fechas;

import java.time.LocalDate;
import java.util.Scanner;

public class Operacionesfechas {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		LocalDate fecha1;
		
		System.out.println("Dame un año:");
		int anyo = teclado.nextInt();
		System.out.println("Dame un mes;");
		int mes = teclado.nextInt();
		System.out.println("Dame un día:");
		int dia = teclado.nextInt();

		fecha1 = LocalDate.of(anyo, mes, dia);
		System.out.println(fecha1.toString());
		
		// Opción 2: a partir de String
		LocalDate fecha2;
		System.out.println("Dame una fecha: (aaaa-mm-dd");
		String cadenaFecha = teclado.nextLine();
		fecha2 = LocalDate.parse(cadenaFecha);
		System.out.println(fecha2.getDayOfWeek());
		
		LocalDate fecha3 = LocalDate.now();
		System.out.println(fecha3.toString());
	}

}
