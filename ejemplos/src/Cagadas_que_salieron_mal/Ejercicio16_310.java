package Cagadas_que_salieron_mal;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio16_310 {

	public static void main(String[] args) {
		Scanner datos = new Scanner(System.in); //Sirve para poder introducir texto
		int numeros[] = new int [55];
		int posicion = 0;
		for (int i = 1; i <= 10; i++) {
			for (int repeticion = 0; repeticion < i; repeticion++) {
				Arrays.fill(numeros, 1, 2, 1);
				posicion++;
				System.out.println(numeros[i]);
				
			}
				
			}
			
		}
	}

}
}