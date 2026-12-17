// Write a Java program to classify temperature into categories:
// Conditions:
// ● temperature < 10 → "Very Cold"
// ● temperature ≥ 10 and < 25 → "Moderate"
// ● temperature ≥ 25 → "Hot
 import java.util.Scanner;

class main5 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int temperature = sc.nextInt();
    if (temperature < 10){
           System.out.println("very cold");
           }
        else if (temperature >= 10 && temperature < 25){
            System.out.println("moderate");
             }
            else if (temperature >= 25){
                System.out.println("hot");
            }
            else {
                System.out.println("data invalid");
            }
    

        
    }
}