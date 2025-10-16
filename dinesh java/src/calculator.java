
public class calculator {
public static void main(String[] args) {
	           	double num1 = 10;
		        double num2 = 5;
		        char operator = ' '; 
		        double result;
		        switch (operator) {
		            case '+':
		                result = num1 + num2;
		                System.out.println("Result: " + result);
		                break;
		            case '-':
		                result = num1 - num2;
		                System.out.println("Result: " + result);
		                break;
		            case '*':
		                result = num1 * num2;
		                System.out.println("Result: " + result);
		                break;
		            case '/':
		                if (num2 != 0) {
		                    result = num1 / num2;
		                    System.out.println("Result: " + result);
		                } else {
		                    System.out.println("Error: Division by zero");
		                }
		                break;
		            default:
		                System.out.println("Invalid operator");
		        }

		        
		        if (operator == '+') {
		            System.out.println("You selected addition.");
		        } else if (operator == '-') {
		            System.out.println("You selected subtraction.");
		        } else if (operator == '*') {
		            System.out.println("You selected multiplication.");
		        } else if (operator == '/') {
		            System.out.println("You selected division.");
		        } else {
		            System.out.println("Please check the operator input.");
		        }
		    }
		}


