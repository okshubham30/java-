//Write a Java program that takes an integer input from the user and checks whether the number
//is positive. 


import java.util.Scanner;

class Main {
    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);
       int num = sc.nextInt();

       if (num > 0) {
             System.out.println("The number is positive.");

       }else{
                System.out.println("The number is not positive.");
       }
    }
}
 