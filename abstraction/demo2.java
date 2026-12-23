class demo2{
    public static void main(String[] args) {

        FuelCar c = new FuelCar();

        c.drive();
        c.accelerate();
        c.sportmode();
        c.stop();

        
    }

}

abstract class car{
   void drive(){

    System.out.println("car is drive");

   }

  abstract void accelerate();

  abstract void stop();

  abstract void sportmode();


}

class FuelCar extends car{

    void drive(){
        System.out.println("fuel car is running");  
    }
        void accelerate(){
        System.out.println("fuel car is accelerate");
    }
            void sportmode(){
        System.out.println("Fuel car sport mode on");
    }
   
   void stop(){
    System.out.println("Car is stop");

   }

}


class ElectricCar extends car{

    void drive(){
        System.out.println("electriccar car is running");  // CHILD CLASS HAVE MORE PRIORITY 
    }
        void accelerate(){
        System.out.println("Electric car is accelerate");
    }
            void sportmode(){
        System.out.println("Electric car sport mode on");
    }
    void stop(){
    System.out.println("Electric Car is stop");

   }


}

