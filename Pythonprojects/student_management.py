class student_management:
    def __init__(self):
        self.students = {}
        self.courses = {}

    def create_student(self, name:str, age:int,email:str,user_id:str):
        if user_id in self.students:
            raise ValueError("A student with this User ID already exists.")
        student = Student(name, age, email, user_id)
        self.students[user_id] = student
        return student

    def get_student(self, user_id):
        if user_id not in self.students:
            raise ValueError("Student with this User ID does not exist.")
        return self.students[user_id]

    def find_students_by_email(self, email):
        return [student for student in self.students.values() if student.email == email]    

    def create_course(self, name, max_capacity = 10):  
        if name in self.courses:
            raise ValueError("A course with this name already exists.")
        course = Course(name, max_capacity)
        self.courses[name] = course
        return course


     def get_course(self, name):
        if name not in self.Courses:
            raise ValueError("Course with this name does not exist.")
        return self.courses[name]

    def enroll_student_in_course(self, user_id, course_name):
        if user_id not in self.students:
            raise ValueError("Student with this User ID does not exist.")
        if course_name not in self.courses:
            raise ValueError("Course with this name does not exist.")
        student = self.students[user_id]
        course = self.courses[course_name]
        student.enroll(course)     


    def assign_grade(self, user_id, course_name, score, highest_score):
        if user_id not in self.students:
            raise ValueError("Student with this User ID does not exist.")
        if course_name not in self.courses:
            raise ValueError("Course with this name does not exist.")
        student = self.students[user_id]
        course = self.courses[course_name]
        if course_name not in student._enrollments:
            raise ValueError("Student is not enrolled in this course.")
        grade = Grade(score, highest_score)
        student._enrollments[course_name].grade = grade        

    def get_student_grade(self, user_id, course_name):
        if user_id not in self.students:
            raise ValueError("Student with this User ID does not exist.")
        if course_name not in self.courses:
            raise ValueError("Course with this name does not exist.")
        student = self.students[user_id]
        if course_name not in student._enrollments:
            raise ValueError("Student is not enrolled in this course.")
        return student._enrollments[course_name].grade    