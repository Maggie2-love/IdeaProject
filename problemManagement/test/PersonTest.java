import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {
    private Person person;

    @BeforeEach
    public void setUp() {
        person = new Person();
    }
    @Test
    public void testThatPersonCanBeCreated() {
        assertNotNull(person);
    }
    @Test
    public void testThatPersonCanAddProblem(){
        Problem problem = new Problem("School fees", ProblemType. FINANCIAL);

        person.addProblem(problem);

        assertEquals(1, person.tellProblems().size());
    }
    @Test
    public void testThatPersonCanAddMultipleProblems(){
        Problem problem1= new Problem("School fees", ProblemType. FINANCIAL);

        Problem problem2 = new Problem("Exam", ProblemType. EDUCATION);

        person.addProblem(problem1);
        person.addProblem(problem2);

        assertEquals(2, person.tellProblems().size());
    }
    @Test
    public void testThatPersonCanSolveProblem(){
        Problem problem = new Problem("School fees", ProblemType. FINANCIAL);

        person.addProblem(problem);
        person.solveProblem(problem);

        assertEquals(0, person.tellProblems().size());
        assertTrue(problem.isSolved());
    }
    @Test
    public void testThatOnlyUnsolvedProblemIsReturned(){
        Problem problem1 = new Problem("School fees", ProblemType. FINANCIAL);
        Problem problem2 = new Problem("Exam", ProblemType. EDUCATION);

        person.addProblem(problem1);
        person.addProblem(problem2);

        person.solveProblem(problem1);

        assertEquals(1, person.tellProblems().size());
        assertTrue(person.tellProblems().contains(problem2));
        assertFalse(person.tellProblems().contains(problem1));
    }
    @Test
    public void testThatPersonHasNoProblemInitially(){
        assertTrue(person.tellProblems().isEmpty());
    }
    @Test
    public void testThatPersonCannotSolveUnknownProblem(){
        Problem problem = new Problem("School fees", ProblemType. FINANCIAL);

        person.solveProblem(problem);

        assertFalse(problem.isSolved());
    }
}
