class interface1{
    public static void main(String[] args) {

        FuelCar c = new FuelCar();
        c.accelerate();
        c.start();
        c.horn();
        c.sportmode();
        
        
    }
}

interface car {
    void start();
    void accelerate();
    void sportmode();
    void horn();
    
}

class FuelCar implements car{

    public void start(){
        System.out.println("Fuel car is start");
    }

     public  void accelerate(){
                System.out.println("Fuel car is accelerated");

    }

   public  void sportmode(){
                System.out.println("Fuel car sport mode  start");
    }

   public void horn(){
                System.out.println("Fuel car harn on");
    }

}

class ElectricCar implements car{

    public void  start(){
        System.out.println("Electric Car is start ");
    }


   public  void accelerate(){

    }

   public void sportmode(){
        
    }

   public void horn(){

    }
}
