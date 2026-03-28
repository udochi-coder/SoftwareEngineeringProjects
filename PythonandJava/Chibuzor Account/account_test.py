
import unittest
from account import Account


class AccountTest(unittest.TestCase):
    def setUp(self):
        self.account = Account("1234")

    def test_that_balance_is_zero(self):
        self.assertEqual(0, self.account.check_balance("1234"))

    def test_deposit5k_balanceis5k(self):
        self.assertEqual(0, self.account.check_balance("1234"))
        self.account.deposit(5000,"1234")
        self.assertEqual(5000, self.account.check_balance("1234"))

    def test_negativeamount_doesnotaffect_balance(self):
        self.assertEqual(0, self.account.check_balance("1234"))
        self.account.deposit(-5000,"1234")
        self.assertEqual(0, self.account.check_balance("1234"))

    def test_thatwithdrawalof2500works(self):
        self.assertEqual(0, self.account.check_balance("1234"))
        self.account.deposit(5000,"1234")
        self.account.withdraw(2500,"1234")
        self.assertEqual(2500, self.account.check_balance("1234"))

    def test_thatexcesswithdrawal_doesnotaffectaccount(self):
        self.assertEqual(0, self.account.check_balance("1234"))
        self.account.deposit(5000,"1234")
        self.account.withdraw(12000,"1234")
        self.assertEqual(5000, self.account.check_balance("1234"))

    def test_negativewithdrawal_doesnotaffectaccount(self):
        self.assertEqual(0, self.account.check_balance("1234"))
        self.account.deposit(5000,"1234")
        self.account.withdraw(-2500,"1234")
        self.assertEqual(5000, self.account.check_balance("1234"))




if __name__ == '__main__':
    unittest.main()
