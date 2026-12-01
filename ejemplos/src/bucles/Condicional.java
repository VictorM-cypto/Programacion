/*Pida numeros hasta uno negativo y suma numeros pares introducidos*/
package bucles;

import java.util.Scanner;

public class Condicional {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		int numero, sumaPares;
		numero = 1; // Para que se cumpla una condicion y pueda entrar en el bucle
		sumaPares = 0;
		
		System.out.println("Dime un número: (0 para salir)");
		numero = teclado.nextInt();
		
		while (numero > 0) {
			if (numero % 2 == 0);
				sumaPares = sumaPares + numeros;
		
			sumaPares = sumaPares + numero;
			System.out.println("Dime un número: (0 para salir)");
			numero = teclado.nextInt();
	}

}
