package cadenas;

import java.util.Scanner;

public class Opercadenas {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in); //Sirve para poder introducir texto
		
		System.out.println("Dame una cadena");
		String cadena;
		cadena = teclado.nextLine();
		
		//Mostrar las posiciones pares de la cadena
		for (int i=0; i<cadena.length();i=i+2) {
			System.out.print(cadena.charAt(i) + " ");
		}
		
		// Pedir al usuario desde qué posicion quiere extraer
		System.out.println("Posicion inicial:");
		int posInicial = teclado.nextInt();
		System.out.println("Posicion final:");
		int posFinal = teclado.nextInt();
		String subcadena = cadena.substring(posInicial, posFinal);
		System.out.println("La subcadena es: " + subcadena);
		// Pedir nombres hasta fin
		do {
			System.out.println("Dame una cadena");
			cadena = teclado.nextLine();
		} while (!cadena.equalsIgnoreCase("fin"));
		

	}

}
