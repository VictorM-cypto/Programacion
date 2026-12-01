package bucles;

import java.util.Scanner;

public class adivinanombre {

	public static void main(String[] args) {
		final String adivina = "Pepe";
		Scanner teclado = new Scanner(System.in);
		String nombre;
		
		System.out.println("Dime un nombre");
		nombre = teclado.nextLine();
		
		if (nombre.equals(adivina)) {
			System.out.println("Enhora buena! Lo has adivinado");
		} else {
			System.out.println("Lo siento. No era ese nombre");
		}

	}

}
