package Condicional;

import java.util.Scanner;


public class COndbien {

	public static void main(String[] args) {
		
		        Scanner teclado = new Scanner(System.in);
		        
		        System.out.println("Dime una nota: ");
		        int nota = teclado.nextInt();
		        
		        // CORRECCIÓN: Añadida llave de apertura
		        if (nota >= 0 && nota <= 10) { 
		            
		            if (nota >= 5) { // Nota: Normalmente el aprobado es con 5 o más (>=)
		                System.out.println("Estas aprobado");
		            } else {
		                System.out.println("NO estas aprobado");
		            }
		            
		        // CORRECCIÓN: Esta llave cierra el primer if antes del else
		        } else { 
		            System.out.println("La nota no es valida");
		        }
		        
		        // CORRECCIÓN: Movido dentro del método main
		        System.out.println("Fin del programa"); 
		    } // Cierra main
		} // Cierra la clase

