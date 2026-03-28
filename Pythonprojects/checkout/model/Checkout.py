class Checkout:
    VAT_RATE = 0.075

    def _init_(self, cart):
        self.__cart = cart
        self.__payment_amount = None
        self.__change = None
        self.__invoice_generated = False
        self.__receipt_generated = False

    def calculate_subtotal(self):
        total = 0
        for product in self.__cart.get_products():
            total += product.get_price() * product.get_product_quantity()
        return total

    def calculate_vat(self):
        return self.calculate_subtotal() * self.VAT_RATE

    def calculate_total(self):
        return self.calculate_subtotal() + self.calculate_vat()

    def generate_invoice(self):
        lines = ["----- INVOICE -----"]

        for product in self.__cart.get_products():
            lines.append(f"{product.get_product_name()} "
                         f"x{product.get_product_quantity()} "
                         f"= {product.get_price() * product.get_product_quantity()}"
            )

        lines.append(f"Subtotal: {self.calculate_subtotal()}")
        lines.append(f"VAT (7.5%): {self.calculate_vat()}")
        lines.append(f"Total: {self.calculate_total()}")

        self.__invoice_generated = True

        return "\n".join(lines)

    def process_payment(self, amount):
        if not isinstance(amount, (int, float)):
            raise ValueError("Payment must be numeric")

        total = self.calculate_total()

        if amount < total:
            raise ValueError("Insufficient payment")

        self.__payment_amount = amount
        self.__change = amount - total

        return self.__change

    def generate_receipt(self):
        if self.__payment_amount is None:
            raise ValueError("Payment has not been processed")

        return ("----- RECEIPT -----\n"
            f"Subtotal: {self.calculate_subtotal()}\n"
            f"VAT: {self.calculate_vat()}\n"
            f"Total: {self.calculate_total()}\n"
            f"Payment: {self.__payment_amount}\n"
            f"Change: {self.__change}\n"
        )