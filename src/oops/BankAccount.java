package oops;

class BankAccount {
    String accountNumber;
    String holderName;
    double balance;

    
    BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    
    void displayBalance() {
        System.out.println("Account Details");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Holder Name    : " + holderName);
        System.out.println("Current Balance: " + balance);
    }

    
    public static void main(String[] args) {
      
        BankAccount account1 = new BankAccount("ACC1001", "Rahul Sharma", 5000.00);
        BankAccount account2 = new BankAccount("ACC1002", "Mohit Sharma", 9000.00);
        account1.displayBalance();
        

        System.out.println();
        account1.deposit(1500.50);

        
        System.out.println();
        account1.displayBalance();
        
        System.out.println();
        account2.displayBalance();
        

        System.out.println();
        account2.deposit(1500.50);

        
        System.out.println();
        account2.displayBalance();
    }

}
