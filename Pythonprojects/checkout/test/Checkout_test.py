import unittest

from model.cart import cart
from model.Checkout import Checkout


class Checkout_test(unittest.TestCase):

    def setUp(self):
        self.cart = cart()
        self.checkout = Checkout(self.cart)

    def test_that_no_calculation_is_done_when_cart_is_empty(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.assertEqual(self.checkout.calculate_subtotal(), 0)
        self.assertEqual(self.checkout.calculate_vat(), 0)
        self.assertEqual(self.checkout.calculate_total(), 0)

    def test_that_calculate_sub_total_returns_subtotal(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.cart.add_product("Rice", 200, 2)
        self.cart.add_product("Beans", 100, 1)

        self.assertEqual(self.cart.get_quantity_of_products(), 2)
        self.assertEqual(self.checkout.calculate_subtotal(), 500)

    def test_that_calculate_vat_returns_vat(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.cart.add_product("Rice", 200, 2)
        self.cart.add_product("Beans", 100, 1)

        self.assertEqual(self.cart.get_quantity_of_products(), 2)
        self.assertEqual(self.checkout.calculate_vat(), 37.5)

    def test_that_calculate_total_returns_total(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.cart.add_product("Rice", 200, 2)
        self.cart.add_product("Beans", 100, 1)

        self.assertEqual(self.cart.get_quantity_of_products(), 2)
        self.assertEqual(self.checkout.calculate_total(), 537.5)

    def test_that_payment_must_be_numeric(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.cart.add_product("Rice", 200, 2)

        with self.assertRaises(ValueError):
            self.checkout.process_payment("abc")

    def test_that_payment_cannot_be_less_than_total(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.cart.add_product("Rice", 200, 2)

        with self.assertRaises(ValueError):
            self.checkout.process_payment(100)

    def test_that_payment_returns_correct_change(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.cart.add_product("Rice", 200, 2)

        total = self.checkout.calculate_total()
        change = self.checkout.process_payment(total + 50)

        self.assertEqual(change, 50)

    def test_that_receipt_is_generated_after_payment(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.cart.add_product("Rice", 200, 2)

        self.checkout.process_payment(self.checkout.calculate_total())
        receipt = self.checkout.generate_receipt()

        self.assertIn("RECEIPT", receipt)

    def test_that_receipt_without_payment_raises_error(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.cart.add_product("Rice", 200, 2)

        with self.assertRaises(ValueError):
            self.checkout.generate_receipt()