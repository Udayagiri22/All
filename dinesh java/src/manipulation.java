
public class manipulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 5382;
		int b = a/1000;
		int c = (a/100)%10;
		int d = (a/10)%10;
		int e = a%10;
		int add = b+e;
		int sub = d-c;
		
		System.out.println(add*sub);

	}

}
