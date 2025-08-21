package Lib;
public class BankAccount {
    private long balacnce ;

    public synchronized void deposit(long amount){
        balacnce += amount ;
    }  

    public synchronized void withdraw(long amount){
        if(balacnce >= amount)
             balacnce -= amount ;
    }

    public long getBalance(){
        return this.balacnce;
         
    }
}
