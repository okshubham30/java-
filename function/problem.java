// 7. Create a method to check whether a number is prime.

class problem{
    public static void main(String[] args) {

        System.out.println(prime(6));
        
    }

    static String prime(int x){
      if( x < 2){
        return "not a prime number";
      }
      for(int i = 2 ; i < x ; i++){
         if ( x % i == 0){
            return " not  a prime number";

         }

      }

      return "prime number";

      
    }
}