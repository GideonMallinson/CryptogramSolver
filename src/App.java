/*
Entry point for the program. Just takes the input and forwards it to a Solution object
 */

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import Solving.PossibleWord;
import Solving.Solution;
import Utility.EnglishHelper;
import Words.CipherWord;
import Words.Word;
import Solving.Guess;

public class App {

    public static void main(String[] args) {

        RunApp(args);
        RunTests();

    }

    private static void RunApp(String[] args) {
        System.out.print("\n");

        if (args.length != 1) {
            System.out.println("Missing ciphertext argument! See README.");
        } else {
            Solution puzzle = new Solution(args[0]);
            if (puzzle.solved == -1)
                System.out.println("Failed! Could not solve cryptogram.");
            else {
                String solution = puzzle.solve();
                System.out.println("Solved! Non-standard words: " + (puzzle.allowedUnsolved == 0 ? 0: puzzle.allowedUnsolved - 1));
                System.out.println(solution);
            }
        }

        System.out.print("\n");
    }

    private static void RunTests() {
        Test.initialize();
        Test.runTests();
    }

}
