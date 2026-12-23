class encapsulation{
public static void main(String[] args) {


bankAccount ba = new bankAccount();

ba.deposite(500);
ba.withdraw(700);

System.out.println(ba.getbalance());




    
    
}   
    }
class bankAccount{
    private double balance;

    public void deposite(int amount) {
        balance += amount;

    }

    public void withdraw(int amount){
        balance -= amount; 
    }

    public double getbalance(){
        return balance;
    } 
 }