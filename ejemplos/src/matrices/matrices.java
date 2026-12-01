package matrices;

public class matrices {

	public static void main(String[] args) {
		final int NUM_ALUMNOS = 10;
		final int NUM_MATERIAS = 6;
		int[][] notas;
		notas = new int[10][6]; // 10 alumnos con 6 módulos matriculados
		// Asignamos notas aleatorias
		for (int alumno=0; alumno<NUM_ALUMNOS; alumno++) {
			for (int materia=0; materia<NUM_MATERIAS; materia++) {
				notas[alumno][materia] = (int)(Math.random()*10); 
			}
		}
		// Mostramos las notas
	} for (int alumno=0; alumno<NUM_ALUMNOS; alumno++) {
		System.out.println("Alumno " + alumno);
	} for (int materia=0; materia<NUM_MATERIAS; materia++) {
				System.out.println("  " +notas[alumno][materia]);
		}
		System.out.println();
} // Calculamos la media de cada alumno
int suma = 0;
for (int alumno=0; alumno<NUM_ALUMNOS; alumno++) {
	for (int materia=0; materia<NUM_MATERIAS; materia++) {
		suma = suma + notas[alumno][materia];
	} 
	media = (double)suma/NUM_ALUMNOS;
	System.out.println("Alumno" + alumno + media);
} // Calculamos la notqa media de cada materia
	for(int materiaa00; materia<NUMN_MATERIAS; materia++) {
	int sumaMateria;
	double mediaMateria;
	for (int materia=0; alumno<NUM_ALUMNOS; alumno++) {
		sumaMateria = sumaMateria + notas[alumno][materia];
	}
	mediaMateria = (double) sumaMateria/NUM_ALUMNOS;
	System.out.println("Materia " + materia + " : " + mediaMateria);
	}
	// Para cada alumno, mostrar la primera suspensa
	for (int alumno=0; alumno<notas.length; alumno++) {
	materia = 0;
	boolean encontrado = false;
	do {
		if (notas[alumno][materia]<5) {
			if (encontrado == true) {
				System.out.println("La primera materia suspensa es "+ materia);
				
			} else {
				System.out.println("No hay materias suspensas");
			}
		}
	}
	}
