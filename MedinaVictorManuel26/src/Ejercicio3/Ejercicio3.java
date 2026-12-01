/*
 * Objetivo: Introducir datos y dependiendo de si la edad introducisa es mayor o igual a 18 saldra una cosa u otra
 * Autor: Víctor Manuel Medina Korri
 * Fecha: 19/10/2026
 */

package Ejercicio3; // Nombre del paquete

import java.util.Scanner; //Para importar la clase Scanner

public class Ejercicio3 { // Nombre de la clase

	public static void main(String[] args) { //Donde empieza nuestro programa
		Scanner datos = new Scanner(System.in); //Sirve para poder introducir texto
		
		String nombre; // Definimos la variable junto a su nombre
		
		String apellidos; // Definimos la variable junto a su nombre
		
		int edad; // Definimos la variable junto a su nombre
		System.out.println("Edad: "); //El texto que saldrá a la hora de pedirnos la edad
		edad = datos.nextInt(); //Lo que permite introducir texto en la variable
		
		datos.nextLine(); // Este comando sirve para que no se encasquille el programa
		
		if (edad >= 18) { // Las condiciones en las cuales el texto de abajo aparecera
			System.out.println("Nombre: "); // El texto que saldrá a la hora de pedirnos el nombre
			nombre = datos.nextLine(); //Lo que permite introducir texto en la variable
			System.out.println("Apellidos: "); // El texto que saldrá a la hora de pedirnos los apellidos
			apellidos = datos.nextLine(); //Lo que permite introducir texto en la variable
			System.out.println("Nombre: " + nombre); // El texto que aparecera en pantalla junto a lo introducido en la variable 'nombre'
			System.out.println("Apellidos: " + apellidos); // El texto que aparecera en pantalla junto a lo introducido en la variable 'apellidos'
			System.out.println("Edad: " + edad); // // El texto que aparecera en pantalla junto a lo introducido en la variable 'edad'
			System.out.println("Usted ha sido admitido"); // El texto que aparecera en pantalla el texto puesto en el out
			
		} else { // La alternativa que se muestra en caso de que las condiciones de la sentencia if no se cumplan
			System.out.println("No tiene la edad requerida para realizar estos estudios."); // La alternativa que se muestra en caso de que las condiciones de la sentencia if no se cumplan
		}

	}

}
