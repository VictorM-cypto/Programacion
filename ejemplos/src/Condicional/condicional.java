package Condicional;

import java.util.Scanner;

public class condicional {
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Dime una nota: ");
		int nota = teclado.nextInt();
		
		if (nota >= 0 && nota <= 10)
		
		if (nota > 5) {
			System.out.println("Estas aprobado");
		} else {
			System.out.println("NO estas aprobado");
		} else {
			  System.out.println("La nota no es valida");
		}
		
		System.out.println("Fin del programa");
	}
	
}
