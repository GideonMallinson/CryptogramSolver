package Solving;
/*
Organization class that performs operations on the text and runs the actual solving code
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import Utility.EnglishHelper;
import Utility.PatternHelper;
import Words.CipherWord;
import Words.Word;

public class Solution {

    public String ciphertext;
    public String processedText;
    public ArrayList<CipherWord> words;
    public HashMap<Character, Character> patternMap; // hashmap mapping each pattern character to it's cooresponding ciphertext character
    public HashMap<Character, Character> textMap; // reverse pattern map

    public List<CipherWord> unguessedWords;
    public List<Guess> guesses;

    public boolean solved = false;

    public Solution(String ciphertext) {
        this.ciphertext = ciphertext.toUpperCase();

        this.processedText = "";
        for (char c : ciphertext.toCharArray()) {
            if (String.valueOf(c).matches("(?!['])\\p{P}"))
                continue;

            processedText += c;
        }

        String pattern = PatternHelper.generatePattern(processedText);

        this.words = new ArrayList<CipherWord>();

        for (String rawWord : processedText.split("[\\s]")) {
            CipherWord word = new CipherWord(rawWord, this);
            words.add(word);
        }

        this.patternMap = new HashMap<Character, Character>();
        this.textMap = new HashMap<Character, Character>();

        for (int i = 0; i < pattern.length(); i++) {
            char p = pattern.toCharArray()[i];
            char c = processedText.toCharArray()[i];

            patternMap.put(p, c);
            textMap.put(c, p);
        }

        this.guesses = new ArrayList<Guess>();
        this.unguessedWords = new ArrayList<CipherWord>();
    }

    public String solve() {

        unguessedWords = new ArrayList<>(words);

        while (!solved) {
            startSolve();
            retryGuess();
        }

        return "";
    }

    public void startSolve() {
        PossibleWord wordToGuess = null;
        for (CipherWord word : unguessedWords) {
            PossibleWord possibleWord = new PossibleWord(word, EnglishHelper.findAllMatches(word, guesses.size() == 0 ? new HashMap<>() : guesses.getLast().dictionary));
            if (wordToGuess == null || possibleWord.matches.size() < wordToGuess.matches.size())
                wordToGuess = possibleWord;
        }

        System.out.println("Guessing on word '" + wordToGuess.word.text + "' | Possible solutions: " + wordToGuess.matches.size());

        guesses.add(new Guess(wordToGuess.word, wordToGuess.matches, guesses.size() == 0 ? null : guesses.getLast()));
    }

    public void retryGuess() {
        boolean done;
        do {
            done = false;
            if (guesses.size() == 0) {
                System.out.println("Failed to guess");
                solved = true;
                return;
            }

            Guess guess = guesses.getLast();

            System.out.println("\nNEW STEP: " + guesses.size() + " guesses in stack" + " | Try #" + guess.tries + " | Words left " + unguessedWords.size());

            System.out.println("Current solution: " + guess.getSolvedText());

            if (!guess.isSolvable()) {
                System.out.println("Current guess exceeded possible solutions. Trimming...");

                if (!unguessedWords.contains(guess.guessedWord))
                    unguessedWords.add(guess.guessedWord);

                guesses.remove(guess);
                continue;
            } else {
                String guessedWord = guess.resolveNextWord();

                System.out.println("Guessed word " + guessedWord + " for " + guess.guessedWord.text);

                if (guess.broken) {
                    System.out.println("Guess broken. Retrying");
                    continue;
                } else {
                    unguessedWords.remove(guess.guessedWord);
                    done = true;
                }
            }

            if (unguessedWords.size() == 0) {
                System.out.println("Solved! " + guess.getSolvedText());
                solved = true;
                return;
            }
        } while (!done);
    }

}
