package Expresiones;

import java.util.Scanner;

public class Expresiones {

	public static void main(String[] args) {
		Scanner datos = new Scanner(System.in); //Sirve para poder introducir texto
		String patron = "[6|7|9][0 - 9]{8}";
		String telefono;
		
		do {
			System.out.println("Dime tu telefono:");
			telefono = datos.nextLine();
		} while (!telefono.matches(patron));
		
		System.out.println("Su teléfonoes: " + telefono);
		
		}

	}


