class Users:
    def __init__(self,age:int, email_address:str, home_address:Address, name:str, password:str,phone:str,role:user):
        self.age = age
        self.email_address = email_address
        self.home_address = home_address
        self.name = name
        self.password = password
        self.phone = phone
        self.role = role


    def get_all_info(self) -> str:
        return "Name: " + self.name + "  Role: " + self.role.value + "  " + "Email: " + self.email + "  Phone: " + self.phone + " " + "Age: " + str(self.age)

