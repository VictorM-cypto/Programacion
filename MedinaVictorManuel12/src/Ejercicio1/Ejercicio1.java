/*El objetivo de este programa es que te pidan diferentes datos sobre la persona que lee esto*/
package Ejercicio1; //Nombre del paquete

import java.util.Scanner; //Para importar la clase Scanner

public class Ejercicio1 { //Nombre de la clase

	public static void main(String[] args) { //Donde empieza nuestro programa
		Scanner datos = new Scanner(System.in); //Sirve para poder introducir texto
		
		String nombre; // Definimos la variable junto a su nombre
		System.out.println("Nombre:"); //El texto que saldrá a la hora de pedirnos el nombre
		nombre = datos.nextLine(); //Lo que permite introducir texto en la variable
		
		String apellidos; // Definimos la variable junto a su nombre
		System.out.println("Apellidos:"); //El texto que saldrá a la hora de pedirnos los apellidos
		apellidos = datos.nextLine(); //Lo que permite introducir texto en la variable
		
		byte edad; // Definimos la variable junto a su nombre
		System.out.println("Edad:"); //El texto que saldrá a la hora de pedirnos la edad
		edad = datos.nextByte(); //Lo que permite introducir texto en la variable
		datos.nextLine(); //Sirve para que no se trave la siguiente variable
		String direc; // Definimos la variable junto a su nombre
		System.out.println("Dirección:"); //El texto que saldrá a la hora de pedirnos la dirección
		direc = datos.nextLine(); //Lo que permite introducir texto en la variable
		
		float altura; // Definimos la variable junto a su nombre
		System.out.println("Altura:"); //El texto que saldrá a la hora de pedirnos la altura
		altura = datos.nextFloat(); //Lo que permite introducir texto en la variable
		
		float peso; // Definimos la variable junto a su nombre
		System.out.println("Peso:"); //El texto que saldrá a la hora de pedirnos el peso
		peso = datos.nextFloat(); // Lo que permite introducir texto en la variable
		
	}

}
