package Solving;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import Words.CipherWord;
import Words.Word;

public class PossibleWord {
    
    public CipherWord word;
    public List<Word> matches;
    public int score;

    public PossibleWord(CipherWord word, List<Word> matches, HashMap<Character, Character> key) {
        this.word = word;
        this.matches = matches;

        if (matches.size() <= 1)
            this.score = matches.size() - 1;
        else {
            List<Character> discoveredLetters = new ArrayList<>();
            for (char c : word.getSolutionPattern().toCharArray())
                if (c != '\'' && !key.containsKey(c) && !discoveredLetters.contains(c))
                    discoveredLetters.add(c);
            
            if (discoveredLetters.size() <= 2)
                score = 1000000 + matches.size();
            else
                score = matches.size();
        }
    }

}
