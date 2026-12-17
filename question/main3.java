// Write a Java program that takes age as input and checks whether the person is eligible to vote. 

import java.util.Scanner;

class main3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("Eligible for vote");
        } else if (age < 18 & age > 0) {
            System.out.println("Not eligible for vote");
        }
        else{
            System.out.println("Invalid age");


        }

    }
}


// this is my first code i write without help of any  ai tool's and without help of any other person 