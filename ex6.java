package LEC3_EX;

import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner (System.in);
        System.out.println("Enter you full name : ");
        String string = keyboard.nextLine();
        StringBuilder inputstring = new StringBuilder (string);
        System.out.println("Full Name Reversed : " + inputstring.reverse());
    }
}
