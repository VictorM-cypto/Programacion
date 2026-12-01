/*
 * Objetivo: Pedir una cantidad de numeros al usuario
 * Autor:
 * Fecha:
 */
package bucles;

import java.util.Scanner;

public class buclefor {

	public static void main(String[] args) {
		Scanner teclado = new Scanner (System.in);
		int cantidadNum, numero;
		
		System.out.println("Cuántos números quieres tratar:");
		cantidadNum = teclado.nextInt();
		
		for (int i = 1; i<= cantidadNum ;i++) {
			System.out.println("Dime el número " + i+":" );
			numero = teclado.nextInt();
		}

	}

}
