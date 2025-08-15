package LEC3_EX;

import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter sentence");
        String input = keyboard.nextLine();
        System.out.println("Sentence Reversed : ");
        StringBuilder input2 = new StringBuilder(input);
        System.out.println(input2.reverse());
    }
}