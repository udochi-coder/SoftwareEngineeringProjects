import unittest
from Student import Student


class StudentTest(unittest.TestCase):


    def make_student(self, name="Peace", age=20,
                     email="ashiegbuudochi@gmail.com",
                     user_id="peace123"):
        return Student(name, age, email, user_id)

    def test_student_creation(self):
        student = self.make_student()
        self.assertEqual(student.get_name(), "Peace")
        self.assertEqual(student.get_age(), 20)
        self.assertEqual(student.get_email(), "ashiegbuudochi@gmail.com")
        self.assertEqual(student.get_user_id(), "peace123")
        self.assertTrue(student._is_active)

    def test_student_update_info(self):
        student = self.make_student()
        student.update_info("Jane", 25,
                            "annalorrence41@gmail.com",
                            "jane456")

        self.assertEqual(student.get_name(), "Jane")
        self.assertEqual(student.get_age(), 25)
        self.assertEqual(student.get_email(), "annalorrence41@gmail.com")
        self.assertEqual(student.get_user_id(), "jane456")

    def test_user_id_validation(self):
        student = self.make_student()

        with self.assertRaises(ValueError):
            student.user_id_validator("1234")

        with self.assertRaises(ValueError):
            student.user_id_validator("12345")

    def test_age_validation(self):
        student = self.make_student()

        with self.assertRaises(ValueError):
            student.age_validator(13)

        with self.assertRaises(ValueError):
            student.age_validator(101)


if __name__ == "__main__":
    unittest.main()