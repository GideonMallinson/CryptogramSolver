package Utility;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import javax.crypto.Cipher;

import Words.CipherWord;
import Words.Word;

public class EnglishHelper {

    private static final String wordFile = "src/data/words.csv";
    private static final int TOP_WORDS = 100000;

    public static List<Word> words;

    public static HashMap<String, List<Word>> patternMap;

    public static void initialize(int topWords) {
        //System.out.println("Initializing dictionary. . .");

        List<String> rawWords = new ArrayList<>();

        try{
            ArrayList<String> rawWordsList = new ArrayList<>(Files.readAllLines(Path.of(wordFile))
            .stream().map(line -> line.split(" ")[0])
            .collect(Collectors.toList()));

            for (int i = 0; i < topWords && i < rawWordsList.size(); i++)
                rawWords.add(rawWordsList.get(i));

            for (String w : new ArrayList<>(rawWords))
                if (w.contains("'") || w.length() < 2)
                    continue;
                else
                    rawWords.add(w + "'s");
        } catch (Exception e) {
            System.out.println("Could not load word file");
            return;
        }

        words = new ArrayList<Word>();
        patternMap = new HashMap<>();

        for (String str : rawWords) {
            if (str.contains("-") || str.matches("/\\d+/"))
                continue;

            if (str.length() == 1 && !(str.charAt(0) == 'A' || str.charAt(0) == 'I'))
                    continue;

            if (str.matches(".*[A-Z].*[A-Z].*"))
                continue;

            if (str.matches("[^A-Z]*[A-Z][^A-Z]*") && str.length() == 2)
                continue;

            str = str.replace('É', 'E');

            Word word = new Word(str);

            if (!patternMap.containsKey(word.pattern))
                patternMap.put(word.pattern, new ArrayList<>());

            patternMap.get(word.pattern).add(word);

            words.add(word);
        }

        //System.out.println("Dictionary initialized!");5
    }

    public static List<Word> findAllMatches(CipherWord word) {
        return findAllMatches(word, new HashMap<>());
    }

    public static List<Word> findAllMatches(CipherWord word, HashMap<Character, Character> key) {

        List<Word> words;

        if (word.text.matches(".*\\d.*")) {
            words = new ArrayList<>();
            words.add(word);
            return words;
        }

        List<Word> matches = new ArrayList<Word>();

        // can be optimized by skipping the known characters check if none are known

        String knownCharactersStr = "";
        for (char c : word.getSolutionPattern().toCharArray()) {
            if (c == '\'') {
                knownCharactersStr += '\'';
            } else if (!key.containsKey(c)) {
                knownCharactersStr += " ";
            } else {
                knownCharactersStr += key.get(c);
            }
        }
        
        boolean[] used = new boolean[26];
        for (char c : key.values())
            if (c >= 'A' && c <= 'Z')
                used[c - 'A'] = true;

        char[] knownCharacters = knownCharactersStr.toCharArray();

        words = patternMap.get(word.pattern);

        if (words == null)
            return new ArrayList<>();

        for (Word wordEntry : words) {
            
                boolean good = true;

                char[] characters = wordEntry.text.toCharArray();
                for (int i = 0; i < characters.length; i++) {
                    if (knownCharacters[i] == ' ') {
                        if (characters[i] >= 'A' && characters[i] <= 'Z' && used[characters[i] - 'A']) {
                            good = false;
                            break;
                        }
                    } else if (knownCharacters[i] != characters[i]) {
                        good = false;
                        break;
                    }
                }

                if (good)
                    matches.add(wordEntry);
            }

        return matches;
    }

}