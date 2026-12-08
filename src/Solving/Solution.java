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

    public static final int MAX_UNSOLVED = 3;
    public int allowedUnsolved;

    public String ciphertext;
    public String processedText;
    public ArrayList<CipherWord> words;
    public HashMap<Character, Character> patternMap; // hashmap mapping each pattern character to it's cooresponding ciphertext character
    public HashMap<Character, Character> textMap; // reverse pattern map

    public List<CipherWord> unguessedWords;
    public List<Guess> guesses;

    public Guess bestGuess;

    public int solved = 0;

    public Solution(String ciphertext) {
        this.ciphertext = ciphertext.toUpperCase();

        this.processedText = "";
        for (char c : this.ciphertext.toCharArray()) {
            if ((c >= 'A' && c <= 'Z') || c == '\'')
                processedText += c;
            else
                processedText += ' ';
        }

        String pattern = PatternHelper.generatePattern(processedText);

        this.words = new ArrayList<CipherWord>();

        for (String rawWord : processedText.trim().split("[\\s]")) {
            if (rawWord.isEmpty())
                continue;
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

        if (words.isEmpty())
            return ciphertext;

        String status = "";

        EnglishHelper.initialize(30000);

        bestGuess = null;
        guesses = new ArrayList<Guess>();

        unguessedWords = new ArrayList<>(words);

        solved = 0;

        while (solved == 0) {
            startSolve();
            retryGuess();
        }

        if (solved == -1) {
            guesses = new ArrayList<Guess>();

            EnglishHelper.initialize(99999999);
            allowedUnsolved = 0;
            do {
                unguessedWords = new ArrayList<>(words);

                solved = 0;

                while (solved == 0) {
                    startSolve();
                    retryGuess();
                }

                allowedUnsolved++;

            } while (allowedUnsolved <= MAX_UNSOLVED && solved == -1);

            if (allowedUnsolved > MAX_UNSOLVED)
                solved = -1;
        }

        Guess finalGuess;
        if (solved == -1) {
            finalGuess = bestGuess;
        } else {
            finalGuess = guesses.getLast();
        }

        tidySolution(bestGuess);

        return buildSolution(bestGuess);
    }

    public String buildSolution(Guess guess) {
        String solution = "";
        for (char c : ciphertext.toCharArray()) {
            if (c >= 'A' && c <= 'Z')
                solution += guess.guessDictionary.get(textMap.get(c));
            else
                solution += c;
        }

        return solution;
    }

    public void tidySolution(Guess guess) {
        List<Character> unMappedPatternCharacters = new ArrayList<>(patternMap.keySet());
        List<Character> unMappedTextCharacters = new ArrayList<>(textMap.keySet());

        List<Character> availableLetters = new ArrayList<>();
        for (int i = 0; i < 26; i++)
            availableLetters.add((char)('A' + i));

        for (Character c : patternMap.keySet()) {
            if (c == '\'')
                continue;

            if (guess.guessDictionary.containsKey(c)) {
                unMappedPatternCharacters.remove(c);
                unMappedTextCharacters.remove(patternMap.get(c));
                availableLetters.remove(guess.guessDictionary.get(c));
            }
        }

        if (availableLetters.size() == 0)
            return;

        for (char c : unMappedPatternCharacters) {
            if (!Character.isLetter(c))
                continue;

            guess.guessDictionary.put(c, availableLetters.getFirst());
            availableLetters.removeFirst();
        }

    }

    public void startSolve() {
        PossibleWord wordToGuess = null;
        
        HashMap<Character, Character> dictionary = guesses.size() == 0 ? new HashMap<>() : guesses.getLast().guessDictionary;

        for (CipherWord word : unguessedWords) {
            PossibleWord possibleWord = new PossibleWord(word, EnglishHelper.findAllMatches(word, dictionary), dictionary);
            if (wordToGuess == null || possibleWord.score < wordToGuess.score)
                wordToGuess = possibleWord;
        }

        //System.out.println("Guessing on word '" + wordToGuess.word.text + "' | Possible solutions: " + wordToGuess.matches.size());

        if (wordToGuess == null)
            return;
        else
            guesses.add(new Guess(wordToGuess.word, wordToGuess.matches, guesses.size() == 0 ? null : guesses.getLast()));
    }

    public void retryGuess() {
        boolean done;
        do {
            done = false;
            if (guesses.size() == 0) {
                //System.out.println("Failed! Cryptogram unsolveable.");
                solved = -1;
                return;
            }

            Guess guess = guesses.getLast();

            while (guess.skipped) {
                //System.out.println("Rejecting previous guess that skipped word");
                guess.unsolveableWords.remove(guess.guessedWord);
                unguessedWords.add(guess.guessedWord);
                guesses.remove(guess);

                if (guesses.size() == 0) {
                    //System.out.println("Failed! Cryptogram unsolveable.");
                    solved = -1;
                    return;
                }

                guess = guesses.getLast();
            }

            //System.out.println("\nNEW STEP: " + guesses.size() + " guesses in stack" + " | Try #" + guess.tries + " | Words left " + unguessedWords.size());

            //System.out.println("Current solution: " + guess.getSolvedText());

            if (!guess.isSolvable()) {
                //System.out.println("Current guess exceeded possible solutions. Trimming...");

                if (guess.canSkip()) {
                    guess.unsolveableWords.add(guess.guessedWord);
                    if (unguessedWords.contains(guess.guessedWord))
                        unguessedWords.remove(guess.guessedWord);
                    guess.doSkip();
                    done = true;
                } else {
                    if (!unguessedWords.contains(guess.guessedWord))
                        unguessedWords.add(guess.guessedWord);
                    guesses.remove(guess);
                    continue;
                }
            } else {
                String guessedWord = guess.resolveNextWord();

                //System.out.println("Guessed word " + guessedWord + " for " + guess.guessedWord.text);

                if (guess.broken) {
                    //System.out.println("Guess broken. Retrying");
                    continue;
                } else {
                    if (bestGuess == null || guess.guessDictionary.keySet().size() > bestGuess.guessDictionary.keySet().size()) {
                        bestGuess = guess;
                    }
                    unguessedWords.remove(guess.guessedWord);
                    done = true;
                }
            }

            if (unguessedWords.size() == 0) {
                //System.out.println("Solved! " + guess.getSolvedText());
                solved = 1;
                return;
            }
        } while (!done);
    }

}
