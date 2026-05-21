

class BankAccount {

    
    private double balance;

    
    BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited Amount: " + amount);
        } else {
            System.out.println("Invalid Deposit Amount!");
        }
    }


    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn Amount: " + amount);
        } else {
            System.out.println("Insufficient Balance or Invalid Amount!");
        }
    }

    
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}


public class BankMangement {

    public static void main(String[] args) {

        
        BankAccount account = new BankAccount(5000);

        
        account.checkBalance();

        account.deposit(2000);
        account.checkBalance();

        account.withdraw(1500);
        account.checkBalance();

        account.withdraw(7000); 
    }
}
