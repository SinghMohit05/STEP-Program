class BankAccount {
    // Private instance variables
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    // Static variables
    private static int totalAccounts = 0;
    private static int accountCounter = 0;

    // Constructor
    public BankAccount(String accountHolderName, double initialDeposit) {
        if (initialDeposit < 0) {
            System.out.println("Initial deposit cannot be negative. Setting to 0.");
            initialDeposit = 0;
        }
        this.accountHolderName = accountHolderName;
        this.balance = initialDeposit;
        this.accountNumber = generateAccountNumber();
        totalAccounts++;
    }

    // Generate account number (static method)
    private static String generateAccountNumber() {
        accountCounter++;
        return String.format("ACC%03d", accountCounter);
    }

    // Static method to get total accounts
    public static int getTotalAccounts() {
        return totalAccounts;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println(amount + " deposited successfully.");
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds! Withdrawal failed.");
            return;
        }
        balance -= amount;
        System.out.println(amount + " withdrawn successfully.");
    }

    // Check balance
    public double checkBalance() {
        return balance;
    }

    // Display account info
    public void displayAccountInfo() {
        System.out.println("------ Account Info ------");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("--------------------------");
    }
}

public class BankSystemDemo {
    public static void main(String[] args) {
        // Create an array of BankAccount objects
        BankAccount[] accounts = new BankAccount[3];

        // Creating accounts
        accounts[0] = new BankAccount("Alice", 1000);
        accounts[1] = new BankAccount("Bob", 2000);
        accounts[2] = new BankAccount("Charlie", 500);

        // Perform transactions
        accounts[0].deposit(500);
        accounts[1].withdraw(1000);
        accounts[2].withdraw(1000);  // Insufficient funds case

        // Display all accounts
        for (BankAccount account : accounts) {
            account.displayAccountInfo();
        }

        // Show static vs instance
        System.out.println("Total Accounts Created: " + BankAccount.getTotalAccounts());
    }
}
