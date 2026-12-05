import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import Solving.Solution;

public class Test {

    public static List<String> ciphers;
    public static List<String> plaintext;

    private static final String testfile = "src/data/tests.txt";

    public static void initialize() {
        ciphers = new ArrayList<>();
        plaintext = new ArrayList<>();

        List<String> rawTests;
        try {
            rawTests = Files.readAllLines(Path.of(testfile));
        } catch (Exception e) {
            System.out.println("Failed to load tests!");
            return;
        }

        for (int i = 0; i < rawTests.size(); i++)
            if (i % 2 == 0)
                ciphers.add(rawTests.get(i));
            else
                plaintext.add(rawTests.get(i));
    }

    public static void runTests() {
        System.out.print("Running " + ciphers.size() + " tests...");

        int[] passed = new int[ciphers.size()]; // 1 = success; 0 = success but not matched; -1 = failed
        String[] solutions = new String[ciphers.size()];

        int successes = 0;

        for (int i = 0; i < ciphers.size(); i++) {
            System.out.print("\rCompleted " + (i) + "/" + ciphers.size() + " (passed " + successes + ")");
            System.out.flush();

            Solution puzzle = new Solution(ciphers.get(i));
            String solution = puzzle.solve();

            if (solution.equals("FAILED"))
                passed[i] = -1;
            else {
                successes++;
                solutions[i] = solution;
                if (evaluateSolution(solution, plaintext.get(i)))
                    passed[i] = 1;
                else
                    passed[i] = 0;
            }
        }

        System.out.println("Tests done!");
        System.out.println(successes + " PASSED | " + (ciphers.size() - successes) + " FAILED\n");
        
        for (int i = 0; i < ciphers.size(); i++) {
            System.out.println("Test #" + (i+1) + " - " + (passed[i] == -1 ? "FAILED" : (passed[i] == 1 ? "PERFECT" : "PASSED")));
            System.out.println(ciphers.get(i));
            if (passed[i] == 1) {
                System.out.println(solutions[i]);
            } else if (passed[i] == 0) {
                System.out.println("Expected " + plaintext.get(i));
                System.out.println("Got      " + solutions[i]);
            } else if (passed[i] == -1) {
                System.out.println("Expected " + plaintext.get(i));
                System.out.println("Got      " + solutions[i]);
            }
            System.out.println();
        }
    }

    public static boolean evaluateSolution(String solution, String correct) {
        try {
            for (int i = 0; i < solution.length(); i ++) {
                if (correct.charAt(i) == '?')
                    continue;
                else if (solution.charAt(i) != correct.charAt(i))
                    return false;
            }
        } catch (Exception e) {
            return false;
        }
        return true;
    }


}
