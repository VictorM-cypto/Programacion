package Fechas;

import java.time.LocalTime;
import java.util.Scanner;

public class Horas {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		LocalTime hora1;
		
		System.out.println("Dame una hora:");
		int horaEntero = teclado.nextInt();
		System.out.println("Dame unos minutos:");
		int minutos = teclado.nextInt();
		
		hora1 = LocalTime.of(horaEntero, minutos);
		System.out.println(hora1);
		
		System.out.println("Dame una hora: (hh:mm)");
		String horaTexto = teclado.nextLine();
		LocalTime hora2 = LocalTime.parse(horaTexto);
		System.out.println(hora2);

		LocalTime hora3 = LocalTime.now();
		System.out.println(hora3);
		
		boolean antes = hora2.isBefore(hora3);
		System.out.println(antes);
	}

}
