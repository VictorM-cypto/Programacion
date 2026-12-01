package Oeradorcond;

import java.util.Scanner;

public class Cond {

	public static void main(String[] args) {
		Scanner datos = new Scanner(System.in);
		
		System.out.println("Dime tu edad: ");
		byte edad = datos.nextByte();
		
		String mensaje;
		mensaje = (edad >= 18) ? "Eres mayor de edad":"Eres menor de edad";
		System.out.println(mensaje);
		
		datos.close();

	}

}