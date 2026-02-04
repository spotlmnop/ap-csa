/**
 * AP CSA UNIT 1: PRIMITIVE TYPES & MCQ MASTERY
 * -------------------------------------------
 * This file is designed for a student who already knows how to code but 
 * needs to learn the specific "traps" of the AP Java Subset.
 */

public class APCSAUnit1Mastery {

    public static void main(String[] args) {
        System.out.println("=== PART 1: CORE CONCEPTS ===");
        integerDivisionTrap();
        castingAndPrecedence();
        moduloPatterns();

        System.out.println("\n=== PART 2: MCQ CHALLENGE SET ===");
        System.out.println("Note: Predict the output before uncommenting the print statements!");
        runMcqChallenges();
    }

    /* ---------------------------------------------------------
     * SECTION 1: THE AP JAVA SUBSET CONCEPTS
     * --------------------------------------------------------- */

    /**
     * TRAP: Integer Truncation
     * In AP CSA, (int / int) always results in an (int). 
     * The decimal is chopped off, NOT rounded.
     */
    public static void integerDivisionTrap() {
        int result1 = 7 / 4;    // Expected: 1.75 -> Actual: 1
        int result2 = 3 / 2;    // Expected: 1.5  -> Actual: 1
        
        System.out.println("7 / 4 = " + result1);
        System.out.println("3 / 2 = " + result2);
    }

    /**
     * TRAP: Casting Precedence
     * (double) has higher precedence than /. 
     * If you cast the whole parenthetical expression, you've already lost the data.
     */
    public static void castingAndPrecedence() {
        double correct = (double) 5 / 2;     // 5.0 / 2 = 2.5
        double incorrect = (double) (5 / 2); // (2) cast to double = 2.0
        
        System.out.println("Correct Cast: " + correct);
        System.out.println("Incorrect Cast: " + incorrect);
    }

    /**
     * TRAP: Modulo (%) Logic
     * Essential for digit manipulation and even/odd logic.
     */
    public static void moduloPatterns() {
        int num = 123;
        int lastDigit = num % 10;   // Isolates the 3
        int removeLast = num / 10;  // Becomes 12
        
        System.out.println("Last digit of 123: " + lastDigit);
        System.out.println("123 without last digit: " + removeLast);
    }

    /* ---------------------------------------------------------
     * SECTION 2: SIMULATED MCQ QUESTIONS
     * --------------------------------------------------------- */

    public static void runMcqChallenges() {
        
        /* * QUESTION 1: Order of Operations
         * What is the value of 'val'?
         * (A) 2.0  (B) 2.5  (C) 0.0  (D) 0.5
         */
        double val = 1 / 2 * 5.0;
        // System.out.println("Q1 Answer: " + val); 


        /* * QUESTION 2: Rounding Idiom
         * In AP CSA, (int)(x + 0.5) is used to round positive doubles.
         * What is the value of 'rounded'?
         */
        double number = 4.6;
        int rounded = (int) (number + 0.5);
        // System.out.println("Q2 Answer: " + rounded);


        /* * QUESTION 3: Mixed Types
         * What does the following print?
         */
        int a = 10;
        double b = 4.0;
        // System.out.println("Q3 Answer: " + (a / 3 + b)); // Remember int/int happens first!


        /* * QUESTION 4: Compound Assignment
         * Trace the value of 'x'.
         */
        int x = 8;
        x %= 3; // x = 2
        x *= 4; // x = 8
        x++;    // x = 9
        // System.out.println("Q4 Answer: " + x);
    }
}