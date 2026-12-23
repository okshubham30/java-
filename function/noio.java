class noio{
    public static void main(String[] args){

        Greet();
        Sum(5,7);
    
    }
    static void Greet(){
        System.out.println( "Hello");
        
    }

    static int Sum(int a, int b){
       int Sum = a + b;
        System.out.println(Sum);
        return Sum;
    }
}
