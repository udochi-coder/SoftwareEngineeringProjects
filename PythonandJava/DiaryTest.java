package Diaryapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;



public class DiaryTest {
    Diary diary;

    @BeforeEach
    public void setUp() {
        diary = new Diary("user1", "password123");

    }
    @DisplayName("Test that the diary is locked by default")
    @Test
    public void testDiaryIsLockedByDefault() {
        assertTrue(diary.isLocked());
        

}