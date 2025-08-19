package SavingsAccount;
public class SavingAccount {
    public double balance;
    public double interestRate = 0.01;
    public String name;

public void cetak(){
System.out.println("Customer: "+ name);
System.out.println("Balance: "+ balance);
System.out.println("interest rate: "+ interestRate);
System.out.println("interest earn: "+ (balance * interestRate));
System.out.println();
}//end method displayCustomer
}//end class SavingsAccount
