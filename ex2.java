package pctexercicio2;

import java.util.Scanner;

public class ex2 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		
		
		 System.out.print("digite uma palavra: ");
	        String texto = receba.nextLine();

	        String inversa = "";

	        for (int i = texto.length() - 1; i >= 0; i--) {
	            inversa += texto.charAt(i);
	        }

	        if (texto.equalsIgnoreCase(inversa)) {
	            System.out.println("e um palindromo");
	        } else {
	            System.out.println("não é um palindromo");
	        }

	
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
