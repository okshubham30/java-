// Abstraction 
// two type of abstrction - low level 
                      //  - high level abstraction 


                      // - low level abstraction

            class Demo{
                public static void main(String[] args) {

                    car c = new car();
                    c.start();
                    c.accelerate();
                    c.stop();
                    
                }
            }


            // low level abstraction

class car{
    
  void start(){

    System.out.println("car is start");
    }

    void accelerate(){
      System.out.println("the car is accelerated 5km per hour ");
    }

    void stop(){
      System.out.println("the car is stop");
    }
}

// high level abstaction  -- demo2 
