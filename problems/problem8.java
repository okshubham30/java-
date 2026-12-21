// Question 8: Print Pyramid Pattern (Medium)
// Write a Java program to print:
//     *
//    * *
//   * * *
//  * * * *
// * * * * *
class problem8 {
    public static void main(String[] args) {

        int row = 5;

        for (int i = 1; i <= row; i++) {

            // Space loop
            for (int j = 1; j <= row - i; j++) {
                System.out.print("  ");
            }

            // Star loop
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}