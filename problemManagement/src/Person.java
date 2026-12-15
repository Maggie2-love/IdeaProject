import java.util.ArrayList;
import java.util.List;

public class Person {
    private List<Problem> problems = new ArrayList<>();

    public void addProblem(Problem problem) {
        problems.add(problem);
    }
    public List<Problem> tellProblems() {
        List<Problem> unSolvedProblems = new ArrayList<>();

        for (Problem problem : problems) {
            if (!problem.isSolved()) {
                unSolvedProblems.add(problem);
            }
        }
        return unSolvedProblems;
    }

    public void solveProblem(Problem problem) {
        if (problems.contains(problem)) {
            problem.solve();
        }
    }
}
