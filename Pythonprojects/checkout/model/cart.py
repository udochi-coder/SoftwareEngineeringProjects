from model.product import product


class cart:
    def _init_(self):
        self.__products = []
        self.__id = 0

    def get_quantity_of_products(self):
        return len(self.__products)

    def add_product(self, name, price, quantity):
        new_product = Product(name, price, quantity, self.__id)
        self.__products.append(new_product)
        self.__id += 1

    def remove_product(self, id):
        for product in self.__products:
            if product.get_id() == id:
                self.__products.remove(product)
                return product
        raise ValueError("Product id is invalid")

    def get_products(self):
        return self.__products.copy()
