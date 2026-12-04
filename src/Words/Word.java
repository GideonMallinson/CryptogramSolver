package Words;
/*
Wrapper for a word with pattern matching functions
*/

import Utility.PatternHelper;

public class Word {

    public String text;
    public String pattern;

    public Word(String text) {
        this.text = text.toUpperCase();
        this.pattern = PatternHelper.generatePattern(this.text);
    }

    public String getPattern() { return pattern; }

}