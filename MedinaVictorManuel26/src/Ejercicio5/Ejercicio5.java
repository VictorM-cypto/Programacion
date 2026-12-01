/*
 * Objetivo: Un programa donde te pide multiples datos y segun la nota te dice como lo has hecho
 * Autor: Víctor Manuel Medina Korri
 * Fecha: 19/10/2026 
 */

package Ejercicio5; // Nombre del paquete

import java.util.Scanner; //Para importar la clase Scanner

public class Ejercicio5 { // Nombre de la clase

	public static void main(String[] args) { //Donde empieza nuestro programa
Scanner datos = new Scanner(System.in); //Sirve para poder introducir texto
		
		String nombre; // Definimos la variable junto a su nombre
		System.out.println("Nombre: "); //El texto que saldrá a la hora de pedirnos el nombre
		nombre = datos.nextLine(); //Lo que permite introducir texto en la variable
		
		String apellidos; // Definimos la variable junto a su nombre
		System.out.println("Apellidos: "); //El texto que saldrá a la hora de pedirnos los apellidos
		apellidos = datos.nextLine(); //Lo que permite introducir texto en la variable
		
		String ciclo; // Definimos la variable junto a su nombre
		System.out.println("Ciclo Formativo: ");
		ciclo = datos.nextLine(); //Lo que permite introducir texto en la variable
		
		int nota; // Definimos la variable junto a su nombre
		System.out.println("Nota académica: "); // El texto que saldra en pantalla a la hora de pedir la nota académica
		nota = datos.nextInt();	//Lo que permite introducir texto en la variable
		
		String notasresultados; // Definimos la variable junto a su nombre
		
		switch (nota) { // Permite seleccionar multiples alternativas y configurar que dependiendo de que alternativa
			case 0: // Primera variable que es posible introducir en el switch
			case 1: // Segunda variable que es posible introducir en el switch
			case 2: // Tercera variable que es posible introducir en el switch
			case 3: // Cuarta variable que es posible introducir en el switch
			case 4: // Quinta variable que es posible introducir en el switch
				notasresultados = "Insuficiente"; // Texto que parece en pantalla en caso de que el usuario introduzca el número 0, 1, 2, 3 o 4
				break; // Sirve para interrumpir y salir del bloque condicional una vez que se ha ejecutado el código del caso coincidente.
			case 5: // Sexta variable que es posible introducir en el switch
				notasresultados = "Suficiente"; // Texto que parece en pantalla en caso de que el usuario introduzca el número 5
				break; // Sirve para interrumpir y salir del bloque condicional una vez que se ha ejecutado el código del caso coincidente.
			case 6: // Septima variable que es posible introducir en el switch
				notasresultados = "Bien"; // Texto que parece en pantalla en caso de que el usuario introduzca el número 6
				break; // Sirve para interrumpir y salir del bloque condicional una vez que se ha ejecutado el código del caso coincidente.
			case 7: // Octava variable que es posible introducir en el switch
			case 8: // Novena variable que es posible introducir en el switch
				notasresultados = "Notable"; // Texto que parece en pantalla en caso de que el usuario introduzca el número 7 u 8
				break; // Sirve para interrumpir y salir del bloque condicional una vez que se ha ejecutado el código del caso coincidente.
			case 9: // Decima variable que es posible introducir en el switch
			case 10: // Onceava variable que es posible introducir en el switch
				notasresultados = "Sobresaliente"; // Texto que parece en pantalla en caso de que el usuario introduzca el número 9 o 10
				break; // Sirve para interrumpir y salir del bloque condicional una vez que se ha ejecutado el código del caso coincidente.
			default: // Variable que aparece en caso de que se ponga un numero diferente a alguna de las variables configuradas en el switch
				notasresultados = "Nota no valida"; // El texto que aparece en pantalla en caso de que las condiciones mencionadas en la línea anterior se cumpla
				break; // Sirve para interrumpir y salir del bloque condicional una vez que se ha ejecutado el código del caso coincidente.
			}
		
		System.out.println("Nombre: " + nombre); // Mostrara por pantalla el texto introducido y la variable 'nombre'
		System.out.println("Apelidos: " + apellidos); // Mostrara por pantalla el texto introducido y la variable 'apellidos'
		System.out.println("Ciclo Formativo: " + ciclo); // Mostrara por pantalla el texto introducido y la variable 'ciclo'
		System.out.println("Nota académica: " + nota + " (" + notasresultados + ")"); // Mostrara por pantalla el texto introducido y la variable 'notas' ademas que mostrara el resultado de la sentencia switch dependiendo del numero introducido.
		
		
	}

}
