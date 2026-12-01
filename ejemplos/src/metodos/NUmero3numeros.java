package metodos;

public class NUmero3numeros {

	public static void main(String[] args) {
		int num1, num2, num3, resultado;
		num1 = 4;
		num2 = 6;
		num3 = 5;
		resultado = suma(num1,num2);
		System.out.println("La suma es: " + resultado);
		resultado = suma(num1,num2,num3);
		
	}
	public static int suma(int numero1, int numero2) {
		int resultado;
		resultado = numero1 + numero2;
		return resultado;
}
	public static int suma(int numero1, int numero2, int numero3) {
		int resultado1, resultado2;
		resultado1 = suma(numero1, numero2);
		resultado2 = suma(resultado1, numero3);
		return resultado2;
}
}