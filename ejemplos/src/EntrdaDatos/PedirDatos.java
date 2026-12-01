package EntrdaDatos;

import java.util.Scanner;

public class PedirDatos {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int unNumero;
		System.out.println("Dame un número:");
		unNumero = teclado.nextInt();
		System.out.println("El número es:" + unNumero);
		teclado.close();
	}

}
