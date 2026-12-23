class scope{

    static String name = "kritarth"; // Global varialbe 
    public static void main(String[] args){

        System.out.println(name);

        int x = 3;  // local variable 
        int y = 7;   // local variable 
       int sum = x + y;

       fun();
        System.out.println(sum);

    }

    static void fun(){
        int x = 3;
        int y = 8;
        int sum = x + y;


    }    

    
}