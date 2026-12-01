package bucles;

import java.util.Scanner;

public class Bucles2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int numero;
		boolean par = false;
		
		do {
			System.out.println("Dime un número (0 para terminar): ");
			numero = teclado.nextInt();
			if (numero % 2 == 0) {
				par = true;
			}
		} while (numero != 0);
		
		if ( par == true) {
		
		System.out.println("Algun número era par");
	}	else {
		System.out.println("Ningun número era par");
	}
	}
	}

