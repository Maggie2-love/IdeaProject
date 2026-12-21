import java.util.ArrayList;
import java.util.List;

public class Diaries {
    private List<Diary> diaries = new ArrayList<>();

    public void add(String username, String password) {
        if(findByUsername(username) != null){
            throw new IllegalArgumentException("Username already exists!");
        }
        Diary diary = new Diary(username, password);
        diaries.add(diary);
    }

    public Diary findByUsername(String userName) {
        for (Diary diary : diaries) {
            if (diary.getUsername().equals(userName)){
            return diary;
            }
        }
        return null;
    }

    public void delete(String username, String password) {
        Diary diary = findByUsername(username);

        if (diary == null) {
            throw new IllegalArgumentException("Username not found");
        }
        if (!diary.isPasswordCorrect(password)){
        throw new IllegalArgumentException("Password not correct");
        }
    }

    public int size() {
        return diaries.size();
    }
}
