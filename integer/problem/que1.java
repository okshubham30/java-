import java.util.Scanner;

class que1{
    public static void main(String[] args) {
        // a number is positive or negative 

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");

        int x = sc.nextInt();
        
        if ( x > 0){
            System.out.println("The number is positive");
        }

        else if (x <0){
        System.out.println("the number is negatinve");
        }
        else 
        System.out.println("the number is 0");

        sc.close();
    }
}

// 1. Write a program to check whether a number is positive or negative.
// 2. Check whether a number is even or odd.
// 3. Check voting eligibility using age.
// 4. Find the greater of two numbers.
// 5. Check whether a number is zero or non-zero.