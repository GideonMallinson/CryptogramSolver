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

        //Solution puzzle = new Solution("ZH DUHQ'W FHUWDLQ ZKB WKH 1984 QHLJKERXUKRRG FHQWUH LVQ'W RXU IDYRXULWH FRORXU, WKRXJK LW'V TXLWH QLFH.");
        //Solution puzzle = new Solution("HSV WRWM'G IVZORHV GSZG UVIMHVSVI ZMW YRYORLGVXZ DVIV DIRGGVM RM GSV XZGZOLTFV ULI GSV GSVZGIV YVULIV 5:00.");
        //Solution puzzle = new Solution("GUR GENIRYYRE PBHYQA'G RKCYNVA JUL XENXRAJHEFG, IEBZR, NAQ MRYQNX JRER CNPXRQ VAFVQR UVF NYHZVAVHZ FHVGPNFR.");
        //Solution puzzle = new Solution("ZJOTLAALYSPUN, KLZZLU, HUK CLYNUBNLU DVU'A ZAVW VBY OVUVBYHISL ALHT MYVT DPUUPUN AOPZ THAJO.");
        //Solution puzzle = new Solution("BL SFJ ENXRS WGH BE MFXNRSVGR VH SXAJ PBKJ IGKJ SB VJ G UGXSXNWIJ NL G UJGX SXJJ. NS CGR RVJPPH GLW IGXQALZPJ");
        //System.out.println(puzzle.solve());

        //Test.initialize();
        //Test.runTests();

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

}
