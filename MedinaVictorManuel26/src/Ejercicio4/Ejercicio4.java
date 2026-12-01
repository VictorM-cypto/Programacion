/*
 * Objetivo: Introducir una serie de datos y realizar calculos
 * Autor: Víctor Manuel Medina Korri
 * Fecha: 19/10/2026
 */
package Ejercicio4; // Nombre del paquete

import java.util.Scanner; //Para importar la clase Scanner

public class Ejercicio4 { // Nombre de la clase

	public static void main(String[] args) { //Donde empieza nuestro programa
		Scanner datos = new Scanner(System.in); //Sirve para poder introducir texto
		
		String nombre; // Definimos la variable junto a su nombre
		System.out.println("Nombre: "); //El texto que saldrá a la hora de pedirnos el nombre
		nombre = datos.nextLine(); //Lo que permite introducir texto en la variable
		
		String apellidos; // Definimos la variable junto a su nombre
		System.out.println("Apellidos: "); //El texto que saldrá a la hora de pedirnos los apellidos
		apellidos = datos.nextLine(); //Lo que permite introducir texto en la variable
		
		int impgas1; // Definimos la variable junto a su nombre
		System.out.println("Importe Gastado 1: "); //El texto que saldrá a la hora de pedirnos el primer importe de gastos
		impgas1 = datos.nextInt(); //Lo que permite introducir texto en la variable
		
		int impgas2; // Definimos la variable junto a su nombre
		System.out.println("Importe Gastado 2: "); //El texto que saldrá a la hora de pedirnos el segundo importe de gastos
		impgas2 = datos.nextInt(); //Lo que permite introducir texto en la variable
		
		int impgas3; // Definimos la variable junto a su nombre
		System.out.println("Importe Gastado 3: "); //El texto que saldrá a la hora de pedirnos el tercer importe de gastos
		impgas3 = datos.nextInt(); //Lo que permite introducir texto en la variable
		
		int impgas4; // Definimos la variable junto a su nombre
		System.out.println("Importe Gastado 4: "); //El texto que saldrá a la hora de pedirnos el cuarto importe de gastos
		impgas4 = datos.nextInt(); //Lo que permite introducir texto en la variable
		
		double suma = impgas1 + impgas2 + impgas3 + impgas4; // El calculo de suma de los 4 importes gastados
		double media = suma / 4; // La media de los importes gastados
		
		System.out.println("Nombre: " + nombre); // Es lo que sale en pantalla, el texto y lo introducido en la variable 'nombre'
		System.out.println("Apellidos: " + apellidos); // Es lo que sale en pantalla, el texto y lo introducido en la variable 'apellidos'
		System.out.println("Importe Gastado1: " + impgas1 + " euros"); // Es lo que sale en pantalla, el texto y lo intyroducido en la variable 'impgas1'
		System.out.println("Importe Gastado2: " + impgas2 + " euros"); // Es lo que sale en pantalla, el texto y lo intyroducido en la variable 'impgas2'
		System.out.println("Importe Gastado3: " + impgas3 + " euros"); // Es lo que sale en pantalla, el texto y lo intyroducido en la variable 'impgas3'
		System.out.println("Importe Gastado4: " + impgas4 + " euros"); // Es lo que sale en pantalla, el texto y lo intyroducido en la variable 'impgas4'
		System.out.println("Importe Medio: " + media +" euros"); // Es lo que sale en pantalla, el texto y lo intyroducido y el resultado del calculo hecho en la variable 'media'
		
		if (media >= 300) { // Las condiciones en las cuales el texto de abajo aparecera
			System.out.println("Enhorabuena has alcanzado los 300 euros este mes, dispone de un descuento de 50 euros."); // El texto que saldra en caso de que las condiciones de arriba se cumplan
		} else { // La alternativa que se muestra en caso de que las condiciones de la sentencia if no se cumplan
			System.out.println("Lo sentimos pero sus compras no han alcanzado los 300 euros este mes, no dispone de descuento."); // La alternativa que se muestra en caso de que las condiciones de la sentencia if no se cumplan
		}


	}

}
