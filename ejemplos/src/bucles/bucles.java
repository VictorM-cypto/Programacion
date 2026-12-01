/*
 * Objetivo: pedir numeros y sumarlos hasta 0
 * Autor:
 * Fecha: 05/10/2026
 */
package bucles;

import java.util.Scanner;

public class bucles {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		
		int numero, suma;
		numero = 1; // Para que se cumpla una condicion y pueda entrar en el bucle
		suma = 0;
		
		System.out.println("Dime un número: (0 para salir)");
		numero = teclado.nextInt();
		
		while (numero !=0) {
			suma = suma + numero;
			System.out.println("Dime un número: (0 para salir)");
			numero = teclado.nextInt();
		
		}
		System.out.println("La suma es: " + suma);
	}

}
