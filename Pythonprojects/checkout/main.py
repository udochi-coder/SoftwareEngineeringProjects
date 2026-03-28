# from model.cart import cart
# from model.Checkout import Checkout
#
#
# def display_menu():
#     print("\n===== CHECKOUT APPLICATION =====")
#     print("1. Add product to cart")
#     print("2. Remove product from cart")
#     print("3. View cart items")
#     print("4. Generate invoice")
#     print("5. Make payment")
#     print("6. Generate receipt")
#     print("7. Exit")
#
#
# pass
#
#
# def main():
#     cart = cart()
#     checkout = Checkout(cart)
#
#     payment_done = False
#
#     while True:
#         display_menu()
#         choice = input("Choose an option: ")
#
#         try:
#             if choice == "1":
#                 name = input("Enter product name: ")
#                 price = float(input("Enter price: "))
#                 quantity = int(input("Enter quantity: "))
#
#                 cart.add_product(name, price, quantity)
#                 print("Product added successfully!")
#
#             elif choice == "2":
#                 product_id = int(input("Enter product ID to remove: "))
#
#                 cart.remove_product(product_id)
#                 print("Product removed successfully!")
#
#             elif choice == "3":
#                 print("\n===== CART ITEMS =====")
#
#                 if cart.get_quantity_of_products() == 0:
#                     print("Cart is empty")
#                 else:
#                     for product in cart.get_products():
#                         print(
#                             f"ID:{product.get_id()} | "
#                             f"{product.get_product_name()} | "
#                             f"Qty:{product.get_product_quantity()} | "
#                             f"Price:{product.get_price()}"
#                         )
#
#             elif choice == "4":
#                 print("\n" + checkout.generate_invoice())
#
#             elif choice == "5":
#                 amount = float(input("Enter payment amount: "))
#                 checkout.process_payment(amount)
#                 payment_done = True
#                 print("Payment successful!")
#
#             elif choice == "6":
#                 if not payment_done:
#                     print("Please make payment first")
#                 else:
#                     print("\n" + checkout.generate_receipt())
#
#             elif choice == "7":
#                 print("Exiting application...")
#                 break
#
#             else:
#                 print("Invalid choice")
#
#         except ValueError as exception:
#             print(f"Error: {exception}")
#
#
# if _name_ == "_main_":
    main()