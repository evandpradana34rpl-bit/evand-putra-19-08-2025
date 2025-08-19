package SavingsAccount;

public class AccountTest {
public static void main(String[] args) {
    SavingAccount sa0001 = new SavingAccount();
    sa0001.balance = 2000;
    sa0001.name = "Evand";
    sa0001.interestRate = 0.02;
    sa0001.cetak();
    SavingAccount sa0002 = new SavingAccount();
    sa0002.balance = 2000;
    sa0002.name = "Putra";
    sa0002.interestRate = 0.02;
    sa0002.cetak();
}
    
    
}
