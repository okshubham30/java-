class main{
    public static void main(String[] args) {
        greet(); 
        greet();
        mod(7, 5);

    
        // square(5); its not call 
       // for calling put this because its return type function than first declere it and than print it 
       int ans = square(5);
       System.out.println(ans);

    }

    static void greet(){
    
    System.out.println("Hello");
    
}

  static void mod(int a , int b){
            System.out.println(a % b);
 }

  static int square(int N){
      return N*N;
  }
}


// - void = Returns nothing.
// - int = Returns an integer.
// - double = Returns a decimal value.
// - String = Returns text.
// - boolean = Returns true or false.

