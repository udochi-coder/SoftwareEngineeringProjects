public class Account {
    private int balance = 0;
    private int pin;
    private String phoneNumber;
    private String AccountNumber;
    private String name;

    public Account(String name,String phoneNumber,int pin) {
        this.pin = pin;
        if (!validatePhoneNumber(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be 11 digits and start with 0!");
        }
        this.AccountNumber=phoneNumber.substring(1);
        this.name=name;
    }

private boolean validatePhoneNumber(String phoneNumber) {
    if (phoneNumber.length() != 11) {
        return false;
    }
    if (!phoneNumber.startsWith("0")) {
        return false;
    }
    return true;
}
    private boolean pin_validation(int userpin) {
        return this.pin == userpin;
    }

    public String checkBalance(String number, int pin) {
        if (!pin_validation(pin)) {
            return "Invalid PIN";
        }
        else {
            return "Balance:" + balance;
        }
    }

    public void deposit(int amount, int pin) {
        if (!pin_validation(pin)) {
            throw new IllegalArgumentException("incorrect pin");
        }
        if (amount <= 0) {
        } else {
            balance = amount + balance;
        }
    }

    public void withdraw(int amount, int pin) {
        if (!pin_validation(pin)) {
            return;
        }
        if (amount > balance) {
        } else {
            balance = balance - amount;
        }
    }
}
