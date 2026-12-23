class integer{
    public static void main(String[] args) {
        

        Integer x  = 600;
        Integer y = 600;

        System.out.println( x == y );
                        // comes false because it compare reference not value  its compare address because hear  data store in heap memory 


        System.out.println(x.intValue() == y.intValue());

             // its give true because it compare value 

       // other method to compare 

       System.out.println(x.equals(y));



        int a = 4;
        int b = 4;

        System.out.println(a == b);


          // it comes true because it is premitive data type it compare value 



    }
}