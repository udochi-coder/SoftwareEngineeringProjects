import unittest

from model.product import product


class producttest(unittest.TestCase):

    def test_that_product_name_can_be_set(self):
        self.product = product("Egg", 200, 1, 1)
        self.assertEqual("Egg", self.product.get_product_name())

    def test_that_empty_name_raises_error(self):
        with self.assertRaises(ValueError):
            product("", 200, 1, 1)

    def test_that_product_price_can_be_set(self):
        self.product = product("Egg", 200, 1, 1)
        self.assertEqual(200, self.product.get_price())

    def test_that_negative_price_raises_error(self):
        with self.assertRaises(ValueError):
            product("Egg", -50, 1, 1)

    def test_that_product_quantity_can_be_set(self):
        self.product = product("Egg", 200, 1, 1)
        self.assertEqual(1, self.product.get_product_quantity())

    def test_that_quantity_less_than_one_raises_error(self):
        with self.assertRaises(ValueError):
            product("Egg", 200, 0, 1)

    def test_that_product_id_can_be_set(self):
        self.product = product("Egg", 200, 1, 1)
        self.assertEqual(1, self.product.get_id())

    def test_that_none_id_raises_error(self):
        with self.assertRaises(ValueError):
            product("Egg", 200, 1, None)

    def test_that_no_id_raises_error(self):
        with self.assertRaises(ValueError):
            product("Egg", 200, 1, None)
