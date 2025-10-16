package stringtasks;
import java.util.Scanner;

public class removewhitespaces {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String s = sc.nextLine();
		for(int i = 0;i<s.length();i++) {
			char ch = s.charAt(i);//dinesh java
			if(!Character.isWhitespace(ch)) {
				System.out.print(ch);
			}
		}
}
	



}
