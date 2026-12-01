/*
 * 
 */

package bucle2233;

import java.util.Scanner;

public class bucle2233 {
	public static void main(String[] args) {
		
	Scanner teclado = new  Scanner(System.in);
	int numero, suma = 0;
	do {
	System.out.println("Dime un número");
	numero = teclado.nextInt();
	suma = suma + numero;	
	} while (numero !=0);
	System.out.println("La suma es: " + suma);
	}	
}
