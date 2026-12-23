package LabPrograms.BankAccount03;
class BankAccount{
    private double balance;

    //Setter method
    public void setBalance(double balance){
        if (balance >=0) {
            this.balance = balance;
        }else{
            System.out.println("Negative balance not allowed");
        }
    }
    //Getter method
    public double getbalance(){
        return balance;
    }
}

public class BankAccountEx {
    public static void main(String[] args) {
        BankAccount b1 =new BankAccount();

        //Setting valid balance
        b1.setBalance(5000);
        System.out.println("Balance: " + b1.getbalance());
        //Trying to set negative balance
        b1.setBalance(-2000);
        //Balance should remain unchanged
        System.out.println("Balance: " + b1.getbalance());

        //Dierct access is not allowed
        //b1.balance =-5000; //Compilation Error

    }

}
