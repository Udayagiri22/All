package stringtasks;

import java.util.Arrays;
import java.util.Scanner;

public class anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the string");
		String s1 = sc. nextLine();
		String s2 = sc. nextLine();
		char c1[] = s1.toCharArray();
		char c2[] = s2.toCharArray();
		Arrays.sort(c1);
		Arrays.sort(c2);
		//String anagramcheck = Arrays.equals(c1, c2)? "Anagrams" : "Not Anagram";//ternary operator
		String anagramcheck;
		if(Arrays.equals(c1, c2)) {
			System.out.println("anagrams ");
			
		}
		else {
			System.out.println(" not anagrams ");
			
		}
		
		
		//System.out.println(anagramcheck);
		}
	

	}


