// Name: Agyei Christabel Adwoa
// Student ID: 22444432
// Question: 1

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        // Phone must be 0 followed by 9 more digits
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        // Check the PIN here
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Invalid PIN");
        }

        this.ownerName = ownerName;
        // Save the other two
        this.phoneNumber = phoneNumber;
        this.pin = pin;

        balance = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance = balance + amount;
        transactionCount = transactionCount + 1;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false; // wrong PIN
        }
        if (amount <= 0 || amount > balance) {
            return false; // bad amount or not enough money
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false; // over today's limit
        }
        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount = transactionCount + 1;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false; // no receiver, or sending to yourself
        }
        if (!withdraw(amount, pin)) {
            return false; // could not take the money out
        }
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin)) {
            return false; // old PIN is wrong
        }
        if (newPin == null || !newPin.matches("\\d{4}")) {
            return false; // new PIN must be 4 digits
        }
        pin = newPin;
        return true;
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

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS "
                + String.format("%.2f", balance);
    }

}