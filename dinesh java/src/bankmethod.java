
public class bankmethod {
	static int currentBalance = 1000;
	public static void customer(){
		System.out.println("Hello, welcome to banking application");
	}
	public  void deposit(int amount) {
		currentBalance = currentBalance+amount;

	} 
	public  void withdrawal(int amount) {
		currentBalance = currentBalance- amount;

	}
	public int  getcurrentBalance() {
		return currentBalance;
		
	}
	


	public static void main(String[] args) {
		
		bankmethod bank = new bankmethod();
		
		customer();
		System.out.println("current balance is : "+bank.getcurrentBalance());
		bank.deposit(500);
		System.out.println("current balance is : "+bank.getcurrentBalance());
		bank.getcurrentBalance();
		System.out.println("current balance is : "+bank.getcurrentBalance());
		
		
		// TODO Auto-generated method stub

	}

}
