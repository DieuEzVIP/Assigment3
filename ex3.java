package LEC3_EX;

import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("------- Program sum of 2 integers ------- ");
        System.out.println("Enter number integer 1 : ");
        int number1 = keyboard.nextInt();
        System.out.println("Enter number integer 2 : ");
        int number2 = keyboard.nextInt();
        int sum = number1+number2;
        System.out.println("Sum = "+sum);
    }
    
}
