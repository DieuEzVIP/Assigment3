package LEC3_EX;

import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        System.out.println("******** Program Average ********");
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter number float 1 : ");
        float number1 = keyboard.nextFloat();
        System.out.println("Enter number float 2 : ");
        float number2 = keyboard.nextFloat();
        float aver = (number1 + number2)/2 ; 
        System.out.println("Average 2 float number =  "+aver);
    }
}