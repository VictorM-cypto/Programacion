/*El objetivo de este programa es crear un enumerado y mostrar las variables*/
package Ejercicio4; //Nombre del paquete

public class Ejercicio4 { //Nombre de la clase
		public enum tamano {pequeña, mediana, grande, extragrande}; //La lista de enumerados
	public static void main(String[] args) { //Donde empieza nuestro programa
		tamano peq = tamano.pequeña; // Creando variable que contiene una de las opciones de la lista
		tamano med = tamano.mediana; // Creando variable que contiene una de las opciones de la lista
		tamano gran = tamano.grande; // Creando variable que contiene una de las opciones de la lista
		tamano extr = tamano.extragrande; // Creando variable que contiene una de las opciones de la lista
		
		System.out.println(peq + " este valor representa el valor más bajo posible");  //El texto que saldrá a la hora de ejecutar el programa poniendo una de las variables de la lista
		System.out.println(med + " este valor representa el valor que se encuentra en un punto medio"); //El texto que saldrá a la hora de ejecutar el programa poniendo una de las variables de la lista
		System.out.println(gran + " este valor representa uno de los valores mas altos pero no el mas alto en tamaño"); //El texto que saldrá a la hora de ejecutar el programa poniendo una de las variables de la lista
		System.out.println(extr + " este valor representa el valor más alto posible en tamaño"); //El texto que saldrá a la hora de ejecutar el programa poniendo una de las variables de la lista
	}

}
