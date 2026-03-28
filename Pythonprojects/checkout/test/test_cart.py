import unittest

from model.cart import cart


class test_cart(unittest.TestCase):
    def setUp(self):
        self.cart = cart()

    def test_that_cart_is_empty_initially(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

    def test_that_items_can_be_added_to_cart(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.cart.add_product("Rice", 200, 1)
        self.cart.add_product("Beans", 200, 1)

        self.assertEqual(self.cart.get_quantity_of_products(), 2)

    def test_that_product_cannot_be_added_to_cart_with_invalid_name(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        with self.assertRaises(ValueError):
            self.cart.add_product(" ", 200, 2)

    def test_that_product_cannot_be_added_to_the_cart_with_invalid_price_(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        with self.assertRaises(ValueError):
            self.cart.add_product("Beans", -5, 2)

    def test_that_product_cannot_be_added__to_the_cart_with_invalid_quantity(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        with self.assertRaises(ValueError):
            self.cart.add_product("Beans", 200, -1)

    def test_that_product_can_be_removed_from_cart_with_valid_id(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)
        self.cart.add_product("Rice", 200, 1)
        self.cart.add_product("Beans", 200, 1)
        self.cart.add_product("Egg", 200, 1)

        self.cart.remove_product(1)
        self.assertEqual(self.cart.get_quantity_of_products(), 2)

    def test_that_product_cannot_be_removed_from_cart_with_invalid_id(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)
        self.cart.add_product("Rice", 200, 1)
        self.cart.add_product("Beans", 200, 1)
        self.cart.add_product("Egg", 200, 1)

        with self.assertRaises(ValueError):
            self.cart.remove_product(4)

    def test_that_removing_from_empty_cart_raises_error(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        with self.assertRaises(ValueError):
            self.cart.remove_product(0)

    def test_that_product_can_be_gotten_from_the_cart(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)

        self.cart.add_product("Rice", 200, 1)
        self.cart.add_product("Beans", 200, 1)
        self.cart.add_product("Egg", 200, 1)

        products = self.cart.get_products()

        self.assertEqual(len(products), 3)

    def test_that_product_ids_increment_properly(self):
        self.assertEqual(self.cart.get_quantity_of_products(), 0)
        self.cart.add_product("Rice", 200, 1)
        self.cart.add_product("Beans", 200, 1)

        products = self.cart.get_products()

        self.assertEqual(products[0].get_id(), 0)
        self.assertEqual(products[1].get_id(), 1)

if __name__ == "__main__":
    unittest.main()