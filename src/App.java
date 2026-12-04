/*
Entry point for the program. Just takes the input and forwards it to a Solution object
 */

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Solving.PossibleWord;
import Solving.Solution;
import Utility.EnglishHelper;
import Words.CipherWord;
import Words.Word;
import Solving.Guess;

public class App {

    public static void main(String[] args) {

        EnglishHelper.initialize();

        Solution puzzle = new Solution("UWG'Z OWSSA QM QZ UWVEG'Z OWSR WG ZXV MQSEZ ZSA FVNIBEV UVFBTTQGT ZIRVE JIZQVGNV");
        System.out.println(puzzle.solve());

    }

}
