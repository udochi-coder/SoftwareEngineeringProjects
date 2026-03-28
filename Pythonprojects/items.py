class items:
    def __init__(self,product:product,quantity:int):
        self.product = product
        self.quantity = quantity



    def get_all_total(self) -> float:
        total = self.quantity * self.product.price
        return total
