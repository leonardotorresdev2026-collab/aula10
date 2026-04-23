package pctexercicio1;

import java.util.Scanner;

public class ex1 {

	public static void main(String[] args) {
		Scanner  receba = new Scanner(System.in);

		String texto = "ontem eu dormi cedinho cedinho";
		System.out.println("o numero de caracteres da string e: " + texto.length());
		
		
		
	
		    String txt = "eaiii meu bom qual e a boa de hoje";
		    System.out.println(txt.toUpperCase());
		    System.out.println(txt.toLowerCase());
		    
		    
		    
		    
		    
		    System.out.println("digite uma frase:");
	        String frase = receba.nextLine();

	        int vogais = 0;
         
	        
	        for (int i = 0; i < frase.length(); i++) {
	            char letra = Character.toLowerCase(frase.charAt(i));

	            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
	                vogais++;
	            }
	        }

	        System.out.println("Quantidade de vogais: " + vogais);
		    
		    
		    
		    
		    
		    
		    
		    
		    
		    
		    
		    
		}
			
		}		
	

	
