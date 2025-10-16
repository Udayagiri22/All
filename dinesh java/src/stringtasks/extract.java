package stringtasks;
import java.util.*;
public class extract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String s = sc.nextLine();
		for(int i = 0;i<s.length();i++) {
			char ch = s.charAt(i);
			if (ch>='0' && ch<='9') {
				System.out.println(ch);
				
			}
		}
		

	}
}


