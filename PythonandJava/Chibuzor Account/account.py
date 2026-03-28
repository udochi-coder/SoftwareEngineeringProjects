from assignment1.first_python_code import amount


class Account:
    def __init__(self, pin):
        self.pin = pin
        self.balance = 0

    def pin_validation(self, pin):
        return pin == self.pin

    def check_balance(self, pin):
        if self.pin_validation(pin) != self.pin_validation(pin):
            return "Invalid PIN"
        else:
        return self.balance

    def deposit(self, amount, pin):
        if self.pin_validation(pin) != self.pin_validation(pin):
            return "Invalid PIN"
        if amount > 0:
            self.balance = self.balance + amount
        return self.balance

    def withdraw(self, amount, pin):
        if self.pin_validation(pin) != self.pin_validation(pin):
            return "Invalid PIN"
        if amount > 0 and amount <= self.balance:
            self.balance = self.balance - amount

        return self.balance