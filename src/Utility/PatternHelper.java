package Utility;

import java.util.Arrays;
import java.util.HashMap;

public class PatternHelper {

    public static String generatePattern(String text) {
        HashMap<Character, Character> table = new HashMap<Character,Character>();
        String pattern = "";
        char nextSub = 'A';

        for (char c : text.toCharArray()) {

            if (c == '\'') {
                pattern += '\'';
                continue;
            }

            if (table.get(c) == null) {
                table.put(c, nextSub);
                nextSub++;
            }

            pattern += table.get(c);
        }

        return pattern;
    }
}
