/*El objetivo de este programa es que te pidan diferentes datos sobre un equipo de lo que parece un deporte*/
package Ejercicio2; //Nombre del paquete

import java.util.Scanner; //Para importar la clase Scanner

public class Ejercicio2 { //Nombre de la clase

	public static void main(String[] args) { //Donde empieza nuestro programa
		Scanner datos = new Scanner(System.in); //Sirve para poder introducir texto
		
		String equipo; // Definimos la variable junto a su nombre
		System.out.println("Nombre del equipo:"); //El texto que saldrá a la hora de pedirnos el nombre del equipo
		equipo = datos.nextLine(); //Lo que permite introducir texto en la variable
		
		int fundacion; // Definimos la variable junto a su nombre
		System.out.println("Fundado en:"); //El texto que saldrá a la hora de pedirnos el año en el que fue fundado 
		fundacion = datos.nextInt(); //Lo que permite introducir texto en la variable
		
		datos.nextLine(); //Lo que permite introducir texto en la variable
		String campus; // Definimos la variable junto a su nombre
		System.out.println("Estadio:"); //El texto que saldrá a la hora de pedirnos el estadio
		campus = datos.nextLine(); //Lo que permite introducir texto en la variable
		
		String capitan; // Definimos la variable junto a su nombre
		System.out.println("Capitán:"); //El texto que saldrá a la hora de pedirnos el estadio
		capitan = datos.nextLine(); //Lo que permite introducir texto en la variable
		
	}

}
