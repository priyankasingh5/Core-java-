public class BankDemo {

    public static void main(String[] args) {
        CheckingAccount c = new CheckingAccount(101);
        System.out.println("Deposite $500...");
        c.deposit(500.00);
        try {
            System.out.println("\nWithdrawing $100...");
            c.withdraw(100.00);
            System.out.println("\nWithdrawing $600...");
            c.withdraw(600.00);

        } catch (InsufficientFoundsException e) {
            System.out.println("Sorry but you are short $" + e.getAmount());
            e.printStackTrace();
        }
    }
}

class InsufficientFoundsException extends Exception {

    private double amount;

    public InsufficientFoundsException(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}

class CheckingAccount {

    private double balance;
    private int number;

    public CheckingAccount(int number) {
        this.number = number;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFoundsException {
        if (amount <= balance) {
            balance -= amount;
        } else {
            double needs = amount - balance;
            throw new InsufficientFoundsException(needs);
        }
    }

    public double getBalance() {
        return balance;
    }

    public double getNumber() {
        return number;
}
}


/*Deposite $500...

Withdrawing $100...

Withdrawing $600...
Sorry but you are short $200.0
InsufficientFoundsException
        at CheckingAccount.withdraw(BankDemo.java:51)
        at BankDemo.main(BankDemo.java:11) */