package Diaryapp;
import java.time.LocalDateTime;
import java.util.ArrayList;


public class Diary {
    private String username;
    private String password;
    private boolean isLocked;
    ArrayList <Entry> entries= new ArrayList<>();


    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = true;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void unlockDiary(String password) {
        if (this.password.equals(password)) {
            this.isLocked = false;
        }
    }
    public void lockDiary() {
        this.isLocked = true;
    }
    public void createEntries(String title,String body) {
        if (!isLocked) {
            int id = entries.size() + 1;
            Entry newEntry = new Entry(id, title, body, LocalDateTime.now());
            entries.add(newEntry);
        }
    }
        public void deleteEntry(int id) {
            if (!isLocked) {
                entries.removeIf(entry -> entry.getId() == id);
            }
        }
    public Entry FindEntryById(int id) {
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        return null;
    }
    public void updateEntry(int id, String newTitle, String newBody) {
        Entry entryToUpdate = FindEntryById(id);
        if (entryToUpdate != null) {
            entryToUpdate.setTitle(newTitle);
            entryToUpdate.setBody(newBody);
        }
    }ppp
}



