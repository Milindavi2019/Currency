package Currencyapp;
import java.util.Scanner;
/**
 * 
 */
public class currency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Currency Converter");
		System.out.println("1. Ruppe to Doller");
		System.out.println("2. Ruppe to Pound");
		System.out.println("3. Ruppe to Euro");
		System.out.println("Enter Your Choice:");
  int choice = scanner.nextInt();
		System.out.println("Enter amount in Rupees:");
		double amount = scanner.nextDouble();
		switch (choice) {
			case 1:
		convertToDoller(amount);
		break;
			case 2:
			convertToPound(amount);
		break;
			case 3:
				convertToEuro(amount);
				break;
				default:
					System.out.println("Invalid Choice");
		}
					scanner.close();
	}
	public static void convertToDoller(double amount) {
		double result=amount/83.2;// TODO Auto-generated method stub
		System.out.printf( "%.2f Rupees=%.2f Dollers\n",amount, result);
	}
	public static void convertToPound(double amount) {
		double result=amount/105.00;
		System.out.printf( "%.2f Rupees=%.2f Pound\n",amount, result);
		// TODO Auto-generated method stub
		
	}
	public static void convertToEuro(double amount) {
		double result =amount / 90.00;
		System.out.printf( "%.2f Rupees=%.2f Pound\n",amount, result);
	
	System.out.printf( "%.2f Ruppes=%.2f Euro\n",amount,result);	
	}

}
