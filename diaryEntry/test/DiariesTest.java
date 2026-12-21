import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiariesTest {
    private Diaries diaries;
    @BeforeEach
    public void setUp() {
       diaries = new Diaries();
    }
    @Test
    public void testThatDiaryCanBeAdded() {
        diaries.add("Magdalene", "1234");

        assertNotNull(diaries.findByUsername("Magdalene"));
    }
    @Test
    public void testThatNonExistingDiaryReturnNull() {
        diaries.add("Magdalene", "1234");

        assertNull(diaries.findByUsername("Maggie"));
    }
    @Test
    public void testThatDiaryCanBeDeleted() {
        diaries.add("Magdalene", "1234");

        diaries.delete("Magdalene", "1234");

        assertNotNull(diaries.findByUsername("Magdalene"));
    }
    @Test
    public void testThatDiaryCannotBeDeletedWithWrongPassword() {
        diaries.add("Magdalene", "1234");

        assertThrows(IllegalArgumentException.class, () ->{
            diaries.delete("Magdalene", "1212");
        });

        assertNotNull(diaries.findByUsername("Magdalene"));
    }
    @Test
    public void testThatDuplicateUsernameCannotBeAllowed() {
        diaries.add("Magdalene", "1234");

        assertThrows(IllegalArgumentException.class, () ->{
            diaries.add("Magdalene", "1212");
        });
    }
    @Test
    public void testThatMultipleDiariesCanBeAdded() {
        diaries.add("Magdalene", "1234");
        diaries.add("Maggie", "1212");

        assertEquals(2, diaries.size());
    }

}
