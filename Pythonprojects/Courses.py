class Course:
    def __init__(self, name:  str,max_capacity: int = 10):
        self.name = name
        self.max_capacity = max_capacity
        self.enrolled_students = []
        self.user_id = user_id
        self.enrolled_ids= []

    def name(self):
        if not isinstance(self._name, str):
            raise ValueError("The Name should not contain numbers.")
        return self._name
    def max_capacity(self):
        if not isinstance(self._max_capacity, int):
            raise ValueError("The Maximum Capacity must be a number.")
        if self._max_capacity < 1:
            raise ValueError("The Maximum Capacity must be at least 1.")
        return self._max_capacity    

    def enrolled_students_count(self):
        return len(self.enrolled_ids)    

    def add_student(self, user_id):
        if user_id in self.enrolled_ids:
            raise ValueError("Student is already enrolled in this course.")
        self.enrolled_ids.append(user_id)    