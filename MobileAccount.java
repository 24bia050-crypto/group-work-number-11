/**
 * Write a description of class MobileAccount here.
 *
 * @author (GROUP NUMBER 9)
 * @version (5/2/2026)
 */
public class MobileAccount {
    private String ownerName;
    private String phoneNumber;
    private double balance;
    private int pin;

    
    public MobileAccount(String ownerName, String phoneNumber, double balance, int pin) {
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
        this.pin = pin;
    }

    
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getPin() {
        return pin;
    }

   
    public void setOwnerName(String ownerName) {
        if (ownerName != null && !ownerName.isEmpty()) {
            this.ownerName = ownerName;
        } else {
            System.out.println("Owner name should be a non-empty string");
        }
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber != null && !phoneNumber.isEmpty()) {
            this.phoneNumber = phoneNumber;
        } else {
            System.out.println("Phone number should be a non-empty string");
        }
    }

    public void setBalance(double balance) {
        if (balance >= 0.0) {
            this.balance = balance;
        } else {
            System.out.println("Balance should be non-negative");
        }
    }

    public void setPin(int pin) {
        if (pin > 0) {
            this.pin = pin;
        } else {
            System.out.println("PIN should be positive");
        }
    }

   
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposited: " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive");
        }
    }

    
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            this.balance -= amount;
            System.out.println("Withdrew: " + amount + ". New balance: " + balance);
        } else {
            System.out.println("Invalid withdraw amount");
        }
    }

    
    public static void main(String[] args) {
        System.out.println("MOBILE ACCOUNT TRACKER");

        
        MobileAccount mob = new MobileAccount("SALUM", "0627571158", 45000000, 314);

       
        System.out.println("Owner: " + mob.getOwnerName());
        System.out.println("Phone: " + mob.getPhoneNumber());
        System.out.println("Balance: " + mob.getBalance());
        System.out.println("PIN: " + mob.getPin());

      
        mob.deposit(5000);
        mob.withdraw(2000);
    }
}
