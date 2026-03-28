class Student:
    def __init__(self, name: str, age: int, email: str, user_id: str):
        self.user_id_validator(user_id)
        self.age_validator(age)

        self.name = name
        self.age = age
        self.email = email
        self.user_id = user_id
        self._is_active = True
        self._enrollments = {}


    def set_name(self, name: str):
        self.name = name

    def get_name(self):
        return self.name

    def set_age(self, age: int):
        self.age_validator(age)
        self.age = age

    def get_age(self):
        return self.age

    def set_email(self, email: str):
        self.email = email

    def get_email(self):
        return self.email

    def set_user_id(self, user_id: str):
        self.user_id_validator(user_id)
        self.user_id = user_id

    def get_user_id(self):
        return self.user_id


    def update_info(self, name: str, age: int, email: str, user_id: str):
        self.user_id_validator(user_id)
        self.age_validator(age)

        self.name = name
        self.age = age
        self.email = email
        self.user_id = user_id


    def user_id_validator(self, user_id: str):
        user_id = user_id.strip()

        if len(user_id) < 5:
            raise ValueError("User ID must be at least 5 characters long.")

        if user_id.isdigit():
            raise ValueError("User ID must contain at least one letter.")

    def age_validator(self, age: int):
        if age < 14 :
            raise ValueError("We only accept students between 14 and 100.")

        if age > 100:
            raise ValueError("We only accept students between 14 and 100.")


    def enroll(self, course):
        if not self._is_active:
            raise ValueError("Inactive students cannot enroll.")

        if course.name in self._enrollments:
            raise ValueError("Already enrolled in this course.")

        course.add_student(self.user_id)
        self._enrollments[course.name] = course