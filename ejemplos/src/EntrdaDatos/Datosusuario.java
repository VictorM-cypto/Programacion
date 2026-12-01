package EntrdaDatos;

import java.util.Scanner;

public class Datosusuario {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
	String nombre; //declaración
	System.out.println("Dame un nombre:");
	nombre = teclado.nextLine();
	
	byte edad;
	System.out.println("Dame tu edad:");
	edad = teclado.nextByte();
	
	float altura;
	System.out.println("Dame tu altura:");
	altura = teclado.nextFloat();
	
	System.out.println("Tu nombre es" + nombre + ", tu edad es" + edad + "y tu altura es" + altura);
	
	}

}
