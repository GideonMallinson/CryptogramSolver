package Solving;

import java.util.List;

import Words.CipherWord;
import Words.Word;

public class PossibleWord {
    
    public CipherWord word;
    public List<Word> matches;

    public PossibleWord(CipherWord word, List<Word> matches) {
        this.word = word;
        this.matches = matches;
    }

}
