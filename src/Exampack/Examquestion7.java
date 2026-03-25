package Exampack;

import java.util.Scanner;
class InsufficientBalanceException extends Exception{
	public InsufficientBalanceException(String message) {
		super(message);
	}
}
public class Examquestion7 {
	static void Account(int b,int min) throws InsufficientBalanceException{
		if(b<min) {
			throw new InsufficientBalanceException("Account balance is below minimum");
		}
		else {
			System.out.println("Account balance is stable");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the amount: ");
		int b = s.nextInt();
		int min =100;
		try {
			Account(b,min);
		}catch(InsufficientBalanceException e) {
			System.out.println(e);
		}
	}

}
