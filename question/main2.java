//Write a Java program to check whether a given integer is even or odd 
import java.util.Scanner;

class main2 {
    public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

         int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println( "even number");

        }
            else {
                System.out.println("odd number");
            }
    }
}
