package exception;
class InvalidPinException extends Exception {
    public InvalidPinException(String message) {
        super(message);
    }
}
// Custom Exception: InvalidAmountException
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}
// Custom Exception: InsufficientBalanceException
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}


    
class Atm {
	private static final int CORRECT_PIN = 1234;
    private static double balance = 5000.0;

	public static void main(String[] args) {
		try {
	           
	            System.out.println("Enter your ATM PIN: ");
	            int enteredPin =1221;
	            if (enteredPin != CORRECT_PIN) {
	            	System.out.println("Error: Incorrect PIN entered.");
	            }
	           
	            double amount = 3000;
	            System.out.println("Enter amount to withdraw: ₹"+amount);

	            if (amount <= 0) {
	                throw new InvalidAmountException("Error: Amount must be greater than zero.");
	            }

	            if (amount > balance) {
	                throw new InsufficientBalanceException("Error: Not enough balance to complete the transaction.");
	            }

	            // Transaction Processing
	            balance -= amount;
	            System.out.println("\nWithdrawal successful.");
	            System.out.println("Remaining balance: ₹" + balance);
	            System.out.println("Thank you for using the ATM.");

	        } catch (InvalidAmountException | InsufficientBalanceException e) {
	            System.out.println(e.getMessage());
	        } catch (Exception e) {
	            System.out.println("An unexpected error occurred. Please try again.");
	        }
	    }
	}

		// TODO Auto-generated method stub

	


