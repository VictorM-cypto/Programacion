/*
 * Objetivo: Introducir 2 números y comprobar cual es mayor a otro
 * Autor: Víctor Manuel Medina Korri
 * Fecha: 19/10/2026
 */
package Ejercicio1; // Nombre del paquete

import java.util.Scanner; //Para importar la clase Scanner

public class Ejercicio1 { // Nombre de la clase

	public static void main(String[] args) { //Sirve para poder introducir texto
		Scanner datos = new Scanner(System.in); //Sirve para poder introducir texto
		
		double num1; // Definimos la variable junto a su nombre
		System.out.println("Introduce un numero: "); //El texto que saldrá a la hora de pedirnos el primer número
		num1 = datos.nextDouble(); //Lo que permite introducir texto en la variable
		
		double num2; // Definimos la variable junto a su nombre
		System.out.println("Introduce un segundo número: "); //El texto que saldrá a la hora de pedirnos el segundo número
		num2 = datos.nextDouble(); //Lo que permite introducir texto en la variable
		
		if (num1 > num2) { // La primera if que nos permite poner una condición para que al introducir los numeros en cierto orden aparezca determinado mensaje
		System.out.println("El primer número es más grande que el segundo"); // Es el mensaje que aparecera en pantalla en caso de que el primer número introducido sea mayor que el segundo
	}	else if (num1 == num2) { // La primera sentencia else if que aparece en caso de que los 2 números introducidos 
		System.out.println("Los numeros introducidos son iguales");  // Es el mensaje que aparecera en pantalla en caso de que los 2 numeros introducido sea igual que el segundo
	}	else if (num1 < num2) { // L a segunda sentencia else if que aparece en el caso de que el primer numero sea menor al segundo
		System.out.println("El primer número es mas pequeño que el segundo"); // Es el mensaje que sale en pantalla en caso de que las condiciones de la segunda sentencia else if se cumplan
	}
}
}