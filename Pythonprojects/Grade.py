class Grade:
    GRADE_POINTS = {
        'A': 70-100,
        'B': 60-69,
        'C': 50-59,
        'D': 40-49,
        'F': 0-39
    }
    def __init__(self, score: int, highest_score: int):
        self.score = score
        self.highest_score = highest_score


        def score(self):
            if not isinstance(self._score, int):
                raise ValueError("The Score must be a number.")
            if self._score < 0 or self._score > 100:
                raise ValueError("The Score must be between 0 and 100.")
            return self._score

        def highest_score(self):
            if not isinstance(self._highest_score, int):
                raise ValueError("The Highest Score must be a number.")
            if self._highest_score < 0 or self._highest_score > 100:
                raise ValueError("The Highest Score must be between 0 and 100.")
            return self._highest_score
        def _str_(self):
            return f"Score: {self.score} / {self.highest_score}"