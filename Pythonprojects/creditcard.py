class creditCard:
    def __init__(self,card_Cvv:str, card_expiration_year:int, month:int,credit_card_number:str, name_on_card:str,Card_Type:card_type):
        self.card_Cvv = card_Cvv
        self.card_expiration_year = card_expiration_year
        self.month = month
        self.credit_card_number = credit_card_number
        self.name_on_card = name_on_card
        self.Card_Type =card_type
