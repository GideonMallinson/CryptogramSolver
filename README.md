# Overview  
Behold, my cryptogram solver project for CMSC-5523-02 Cryptography.  
  
This cryptogram solver boasts the following features (be amazed):  
- Solves cryptograms!  
- Supports up to 3 non-standard words (and makes guesses of a certain quality)  
- A robust dictionary of 140k words (both British and American spellings)  

Need a cryptogram to try? I hear this one's good.  
`QF. XVA VP SGDPLWD SXQ GVZZ ULEDCMZZJ BVKD WD CMZZ TFDQVO LX OUVP EFLRDTO.`
  
# Instructions
Here's how you run my project: 
1. Download the code
2. Run cryptogram-solver.jar from the terminal IN THE PROJECT folder. (it needs access to the words.csv file)  
`java -jar cryptogram-solver.jar`
3. Input your ciphertext and press enter
4. Wait
5. Be amazed

# Room for Improvement
If I had more time, I would make the following improvements to the solver
1. Better letter guessing for non-standard words by smartly choosing whether to use a vowel or a consonant
2. Multi-threading for optimization (ran out of time or this would have been fun)
3. Different word scoring formula (I could experiment with a few others)

# AI Disclosure
I used Claude Opus 5.5 to produce the 190 test cases in tests.txt, but all code is my own.