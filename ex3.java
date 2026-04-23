package pctexercicio3;

import java.util.Scanner;

public class ex3 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);
		
	System.out.println("digite um numero binario ");
    
     String texto = receba.nextLine();

     int contador = 0;

     for (int i = 0; i < texto.length(); i++) {
         if (texto.charAt(i) == '1') {
             contador++;
         }
     }

     System.out.println("Quantos 1 tem: " + contador);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
