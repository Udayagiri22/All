
package stringtasks;
import java.util.Scanner;

public class NONREPEATED {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the string");
		String s1 = sc. nextLine();
		for(int i =0;i<s1.length();i++) {
			char ch = s1.charAt(i);
			if (s1.indexOf(ch)==s1.lastIndexOf(ch)) {
				System.out.print(ch);
			}
			
		}
	

	}

}
