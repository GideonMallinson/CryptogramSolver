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

        //Solution puzzle = new Solution("ZH DUHQ'W FHUWDLQ ZKB WKH 1984 QHLJKERXUKRRG FHQWUH LVQ'W RXU IDYRXULWH FRORXU, WKRXJK LW'V TXLWH QLFH.");
        Solution puzzle = new Solution("HSV WRWM'G IVZORHV GSZG UVIMHVSVI ZMW YRYORLGVXZ DVIV DIRGGVM RM GSV XZGZOLTFV ULI GSV GSVZGIV YVULIV 5:00.");
        System.out.println(puzzle.solve());

    }

}
