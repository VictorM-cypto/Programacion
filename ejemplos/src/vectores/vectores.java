/*
 * Objetivo: alamacenar edades y calcular la media 
 */

package vectores;

public class vectores {

	public static void main(String[] args) {
		final int TAMANYO = 40;
		int suma = 0;
		double media;
		int edad[]; // Declaración
		edad = new int[30]; // Instanciación
		
		edad[0] = 18;
		edad[1] = 30;
		
		for (int i=0; i<edad.length; i++) {
			edad[i] = (int) (Math.random()*50);
	}
	for (int i=0; i<edad.length; i++) {
		System.out.println("Posición " + i + " está el valor " + edad[i]);
	}
	// Recorre el vector y acumula las edades 
	int sumaEdades = 0;
	for (int i=0; i<edad.length; i++) {
		sumaEdades = sumaEdades + edad[i];
	}
	double mediaEdad;
	mediaEdad = (double)sumaEdades/edad.length;
	System.out.println("La media de edad es: " + mediaEdad);
	// Mostrar las edades y su posición que están por encima de la media
	for (int i=0; i<edad.length; i++) {
		System.out.println("La edad " + edad[i] + " está en la posición " + i);
	}
}
}
