class billing_information:
    def __init__(self,receivers_phone_number:str, reciever_name:str, delivery_address:Address,Credit_Card_information:creditcard):
        self.receivers_phone_number = receivers_phone_number
        self.reciever_name = reciever_name
        self.delivery_address = delivery_address
        self.Credit_Card_information = Credit_Card_information
