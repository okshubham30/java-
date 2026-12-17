//Write a Java program that takes two integers as input and prints which one is greater. 

import java.util.Scanner;

class main4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        if ( num1 > num2){
            System.out.println(num1 + "is a greater number");
        }
        else if (num2 > num1){
            System.out.println(num2 + " is a greater number ");
        }
        else{
            System.out.println("Both number are equal");
        }
    }
}