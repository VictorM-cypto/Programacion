package metodos;

public class SumaNumeros {

	public static void main(String[] args) {
		int num1, num2, resultado;
		num1 = 4;
		num2 = 6;
		resultado = suma(num1,num2);
		System.out.println("La suma es: " + resultado);

	}
	// Calcula la suma de dos números
	public static int suma(int numero1, int numero2) {
		int resultado;
		resultado = numero1 + numero2;
		return resultado;
	}
	
}
