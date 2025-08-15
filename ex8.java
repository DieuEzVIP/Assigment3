package LEC3_EX;

import java.util.Scanner;

public class ex8 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner (System.in);
        System.out.println("Enter world ");
        String input = keyboard.nextLine();
        String[] output = input.split(" ");
        for(String output1 : output)
        {
            System.out.println(output1);
        }
    }
}