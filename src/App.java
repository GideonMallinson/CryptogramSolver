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

        //Solution puzzle = new Solution("JLP GHZPJ FMT KCHTV M UEZNQLPTSMHF TPMS JLP NWHBLHN VHSZTR LZN AIUBHF CT JLP OZDCKCTC.");
        //System.out.println(puzzle.solve());

        RunApp(args);
        //RunTests();

    }

    private static void RunApp(String[] args) {
        System.out.println("Solving cryptogram. . .");


        String ciphertext;
        if (args.length != 1) {
            System.out.println("Enter cryptogram:");
            ciphertext = new Scanner(System.in).nextLine();
        } else {
            ciphertext = args[0];
        }

        Solution puzzle = new Solution(ciphertext);
        String solution = puzzle.solve();
        System.out.print("\n");
        if (puzzle.solved == -1) {
            System.out.println("Failed! Could not solve cryptogram. Best guess:");
        } else {
            System.out.println("Solved! Non-standard words: " + (puzzle.allowedUnsolved == 0 ? 0: puzzle.allowedUnsolved - 1));
        }
        System.out.println(solution);

        System.out.print("\n");
    }

    private static void RunTests() {
        Test.initialize();
        Test.runTests();
    }

}
