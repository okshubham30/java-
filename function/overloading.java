class overloading{
    public static void main(String[] args) {

        add(10, 20);
        add(10, 30, 20);

        System.out.println(add(173, 103, 137));
        
    }

    // this method is known as method overloading 

    // when a multiple method have same name but different parameter list is known as method overloading 

    static int add(int a, int b, int c){
                return a + b + c;

    }
    static void add(int a , int b){
        System.out.println(a + b);

    }
}