package stringtasks;

import java.util.Scanner;

public class Stringreverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        
		        System.out.print("Enter a sentence: ");
		        String input = sc.nextLine();

		        // Split into words
		        String[] words = input.split(" ");
		        String result = "";

		       
		        for (String word : words) {
		            String reversed = "";
		            for (int i = word.length() - 1; i >= 0; i--) {
		                reversed += word.charAt(i);
		            }
		            result += reversed + " ";
		        }

		        
		        System.out.println("Reversed Words: " + result.trim());

		       
		    }
		}

	


