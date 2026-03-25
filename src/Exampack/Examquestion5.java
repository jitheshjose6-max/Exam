package Exampack;

import java.util.Scanner;
class NegativeNumberException extends Exception {
 public NegativeNumberException(String message) {
     super(message);
 }
}

public class Examquestion5 {
 static void Number(int num) throws NegativeNumberException {
     if (num< 0) {
         throw new NegativeNumberException("Negative number is not allowed.");
     } else {
         System.out.println("Valid number");
     }
 }
public static void main(String[] args) {
     Scanner s = new Scanner(System.in);
     System.out.print("Enter a number: ");
     int num = s.nextInt();
     try {
         Number(num);
     } catch (NegativeNumberException e) {
         System.out.println(e);
     }
     }
}

