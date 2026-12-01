package cadenas;

import java.util.Scanner;

public class Nombreapellidofecha {
	
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in); //Sirve para poder introducir texto
		System.out.println("Dame tu nombre: ");
		String nombre;
		nombre = teclado.nextLine();
		
		System.out.println("Dame tu apellido 1: ");
		String apellido1;
		apellido1 = teclado.nextLine();
		
		System.out.println("Dame tu apellido 2: ");
		String apellido2;
		apellido2 = teclado.nextLine();
		
		
		System.out.println("Dame tu DNI: ");
		String dni;
		dni = teclado.nextLine();
		
		char primeraletra = nombre.charAt(0);
		String subApellido1 = apellido1.substring(0,3);
		String subApellido2 = apellido2.substring(0,3);
		String subDni = dni.substring(5, 8);
		System.out.println(primeraletra+subApellido1+subApellido2+subDni);
	}
}
