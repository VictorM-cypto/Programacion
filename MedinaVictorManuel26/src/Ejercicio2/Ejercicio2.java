/*
 * Objetivo: Introducir números y comparar cual es mayor
 * Autor: Víctor Manuel Medina Korri
 * Fecha: 19/10/2026
 */
package Ejercicio2; // Nombre del paquete

import java.util.Scanner; //Para importar la clase Scanner

public class Ejercicio2 { // Nombre de la clase

	public static void main(String[] args) { //Sirve para poder introducir texto
		Scanner datos = new Scanner(System.in); //Sirve para poder introducir texto

			String nombre; // Definimos la variable junto a su nombre
			System.out.println("Nombre: "); //El texto que saldrá a la hora de pedirnos el nombre
			nombre = datos.nextLine(); //Lo que permite introducir texto en la variable
			
			int edad; // Definimos la variable junto a su nombre
			System.out.println("Edad: "); //El texto que saldrá a la hora de pedirnos la edad
			edad = datos.nextInt(); //Lo que permite introducir texto en la variable
			
			int nota; // Definimos la variable junto a su nombre
			System.out.println("Nota académica: "); //El texto que saldrá a la hora de pedirnos la nota académica
			nota = datos.nextInt(); //Lo que permite introducir texto en la variable
			
			if (edad > 18 && nota > 7) { // Las condiciones en las cuales el texto de abajo aparecera
				System.out.println(nombre + ", usted ha sido admitido en el curso, cumple las condiciones requeridas"); // El texto que saldra en caso de que las condiciones de arriba se cumplan
				
			} else { // La alternativa que se muestra en caso de que las condiciones de la sentencia if no se cumplan
				System.out.println(nombre + ", lo sentimos, no ha sido admitido en el curso ya que no cumple los requisitos mínimos"); // La alternativa que se muestra en caso de que las condiciones de la sentencia if no se cumplan
			}
		
	}

}
