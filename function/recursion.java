class recursion{
    public static void main(String[] args) {

        System.out.println(fact(5));
        
    }
    

    static int fact(int n){
        if (n == 1){
           return 1;
        }
        else 
        return  n * fact(n-1);

        // when a method called itself is called recutsion
        // a recursive conditon must have base condition to stop recursion 
    }
}