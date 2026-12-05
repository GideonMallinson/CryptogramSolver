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
        //Solution puzzle = new Solution("HSV WRWM'G IVZORHV GSZG UVIMHVSVI ZMW YRYORLGVXZ DVIV DIRGGVM RM GSV XZGZOLTFV ULI GSV GSVZGIV YVULIV 5:00.");
        //Solution puzzle = new Solution("GUR GENIRYYRE PBHYQA'G RKCYNVA JUL XENXRAJHEFG, IEBZR, NAQ MRYQNX JRER CNPXRQ VAFVQR UVF NYHZVAVHZ FHVGPNFR.");
        //Solution puzzle = new Solution("ZJOTLAALYSPUN, KLZZLU, HUK CLYNUBNLU DVU'A ZAVW VBY OVUVBYHISL ALHT MYVT DPUUPUN AOPZ THAJO.");
        //Solution puzzle = new Solution("AOL GGGG, EEEFFF, XEXEXE, HUK TTUUVVWW DLYL UVA PU AOL KPJAPVUHYF.");
        //System.out.println(puzzle.solve());

        Test.initialize();
        Test.runTests();

    }

}
