package Words;

import Solving.Solution;

public class CipherWord extends Word {
    
    public Solution solution;

    public CipherWord(String text, Solution solution) {
        super(text);
        this.solution = solution;
    }

    public String getSolutionPattern() {
        String sPattern = "";

        for (char c : this.text.toCharArray()) {
            if (c == '\'') {
                sPattern += '\'';
                continue;
            }

            sPattern += solution.textMap.get(c);
        }

        return sPattern;
    }

}
