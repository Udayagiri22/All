package stringtasks;
import java.util.*;

public class alpha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*for(char c='z';c>='a';c--) {
			System.out.println(c);*/
		/*Scanner sc = new Scanner(System.in);
		int s = sc.nextInt();
		int d= sc.nextInt();
		char c = sc.next().charAt(0);
		int result;
		
		switch(c) {
		case '+':
			result = s + d;
			System.out.println("result"+ result);
			break;
		
		}*/
		
		
		
	  Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
				
		
		
		
		
		
		int b = a/1000;
		int c = (a/100)%10;
		int d = (a/10)%10;
		int e = a%10;
		int add = b+e;
		int sub = d-c;
		
		System.out.println(add*sub);
		
		
		
			
			
		}
}




