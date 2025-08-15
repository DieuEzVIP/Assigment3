package LEC3_EX;

import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter name ");
        String name = keyboard.nextLine();
        System.out.println("Enter age");
        int age = keyboard.nextInt();
        System.out.println("Hello "+ name +" " + age + " years old ");
       
    }
   
}
