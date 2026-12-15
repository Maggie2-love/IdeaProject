import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProblemTest {
    private Problem problem;

    @BeforeEach
    public void setUp() {
        problem = new Problem("School fees", ProblemType.FINANCIAL);
    }
    @Test
    public void testThatProblemCanBeCreated() {
        assertNotNull(problem);
    }
    @Test
    public void testThatProblemHasAName() {
        assertEquals("School fees", problem.getName());
    }
    @Test
    public void testThatProblemHasAType() {
        assertEquals(ProblemType.FINANCIAL, problem.getType());
    }
    @Test
    public void testThatNewProblemIsUnsolved() {
        assertFalse(problem.isSolved());
    }
    @Test
    public void testThatProblemCanBeSolved() {
        problem.solve();

        assertTrue(problem.isSolved());
    }
}
