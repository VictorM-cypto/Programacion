/*
* Objetivo : declarar e inicializar varias variables
* Autor:
* Fecha: 
*/
package variables;

public abstract class TiposDeVariables {

	public static void main(String[] args) {
		
		byte edadAlumno;  //Declaramos la variable edadAlumno
		edadAlumno = 18;  // Inicializamos la variable edadAlumno
		System.out.println("La edad del alumno es: "+ edadAlumno);
		edadAlumno = 4;
		System.out.println("La nueva edad del alumno es: "+ edadAlumno );
		
		char letra;
		letra = 'a';
		System.out.println("La letra es: "+ letra);
		float numero;
		numero = 5;
		System.out.println("EL numero es: "+ numero);
		
		String nombre = "Pepe";
	}

}
