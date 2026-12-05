package Solving;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import Words.CipherWord;
import Words.Word;

public class Guess {

    public HashMap<Character, Character> dictionary; // pattern letter -> correct letter
    public HashMap<Character, Character> reverseDictionary;

    public HashMap<Character, Character> guessDictionary;
    public HashMap<Character, Character> reverseGuessDictionary;

    private Solution solution;

    public List<CipherWord> unsolveableWords;

    public CipherWord guessedWord;
    public List<Word> possibleSolutions;
    public int tries;

    public boolean skipped;

    public boolean broken;

    public Guess(CipherWord guessedWord, List<Word> possibleSolutions, Guess previousGuess) {
        this.solution = guessedWord.solution;
        this.guessedWord = guessedWord;
        this.possibleSolutions = possibleSolutions;
        this.tries = 0;
        this.skipped = false;

        if (previousGuess == null) {
            this.dictionary = new HashMap<>();
            this.unsolveableWords = new ArrayList<>();
        } else {
            this.dictionary = new HashMap<>(previousGuess.guessDictionary);
            this.unsolveableWords = new ArrayList<>(previousGuess.unsolveableWords);
        }

        reverseDictionary = new HashMap<>();

        for (char key : dictionary.keySet())
            reverseDictionary.put(dictionary.get(key), key);

        this.guessDictionary = new HashMap<>();

    }

    public String resolveNextWord() {
        Word word = possibleSolutions.get(tries);
        tries++;

        broken = !resolveWord(guessedWord, word);

        return word.text;
    }

    public boolean resolveWord(CipherWord nextWord, Word guessedWord) {
        guessDictionary = new HashMap<>(dictionary);
        reverseGuessDictionary = new HashMap<>(reverseDictionary);

        char[] characters = guessedWord.text.toCharArray();
        char[] patternCharacters = nextWord.getSolutionPattern().toCharArray();

        for (int i = 0; i < nextWord.text.length(); i++) {

            if (characters[i] == '\'')
                continue;

            if ((guessDictionary.containsKey(patternCharacters[i]) && guessDictionary.get(patternCharacters[i]) != characters[i])
                 || (reverseGuessDictionary.containsKey(characters[i]) && reverseGuessDictionary.get(characters[i]) != patternCharacters[i]))
                return false;

            guessDictionary.put(patternCharacters[i], characters[i]);
            reverseGuessDictionary.put(characters[i], patternCharacters[i]);
        }

        //System.out.println(guessedWord.text + " changed the dictionary!");
        
        return true;
    }

    public boolean isSolvable() {
        return tries < possibleSolutions.size();
    }

    public boolean canSkip() {
        return unsolveableWords.size() < solution.allowedUnsolved;
    }

    public String getSolvedText() {
        String text = "";

        for (CipherWord word : solution.words) {
            char[] wordCharacters = word.text.toCharArray();
            char[] wordPattern = word.getSolutionPattern().toCharArray();

            for (int i = 0; i < wordPattern.length; i++)
                if (guessDictionary.containsKey(wordPattern[i])) {
                    wordCharacters[i] = guessDictionary.get(wordPattern[i]);
                }
            
            for (char c : wordCharacters) {
                text += c;
            }

            text += " ";
        }

        return text;
    }

    public void doSkip() {
        guessDictionary = dictionary;
        reverseGuessDictionary = reverseDictionary;
        skipped = true;
    }

}
