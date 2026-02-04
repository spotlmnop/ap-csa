/**
 * TOPIC: Using Objects (String and Math Classes)
 * COOPERATIVE GOAL: Master the AP Java Subset for Unit 2.
 * * COACH'S TIP: Remember that Strings are IMMUTABLE. Methods do not 
 * change the original string; they return a NEW string.
 */

public class APCSAUnit2Mastery {

    public static void main(String[] args) {
        stringMethodsLab();
        mathMethodsLab();
        practiceChallenges();
    }

    public static void stringMethodsLab() {
        System.out.println("--- 1. STRING METHODS ---");
        
        String phrase = "AP CSA is fun"; 
        // Indexing:    0123456789012 (Total length 13)

        // .length() -> Returns total characters
        int len = phrase.length(); // returns 13 
        
        // .indexOf(String str) -> Returns index of first occurrence or -1
        int index = phrase.indexOf("CSA"); // returns 3 
        
        /**
         * SUBSTRING: The most common point of confusion on the exam.
         * phrase.substring(start, end) -> Includes 'start', EXCLUDES 'end'. [cite: 123]
         * phrase.substring(start) -> From 'start' to the very end.
         */
        String sub1 = phrase.substring(3, 6); // "CSA" (Indices 3, 4, 5) [cite: 65, 123]
        String sub2 = phrase.substring(7);    // "A is fun" 

        // .equals(String other) -> Use this for content. NEVER use == for Strings! [cite: 125]
        boolean isEqual = phrase.equals("ap csa is fun"); // false (Case sensitive) 

        System.out.println("Original: " + phrase);
        System.out.println("Substring(3,6): " + sub1);
        System.out.println("Check Equality: " + isEqual);
        System.out.println();
    }

    public static void mathMethodsLab() {
        System.out.println("--- 2. MATH CLASS (STATIC METHODS) ---");
        
        /**
         * AP SUBSET REQUIREMENTS:
         * Math.abs(int/double) -> Absolute value.
         * Math.pow(double base, double exp) -> Returns a DOUBLE.
         * Math.sqrt(double x) -> Returns a DOUBLE.
         * Math.random() -> Returns [0.0, 1.0). [cite: 121]
         */

        double squareRoot = Math.sqrt(25); // 5.0
        double power = Math.pow(2, 3);     // 8.0
        
        // MATH.RANDOM() FORMULA: (int)(Math.random() * range) + min
        // Example: Random integer between 1 and 10
        int randomNum = (int)(Math.random() * 10) + 1;

        System.out.println("Sqrt of 25: " + squareRoot);
        System.out.println("2^3: " + power);
        System.out.println("Random 1-10: " + randomNum);
        System.out.println();
    }

    public static void practiceChallenges() {
        System.out.println("--- 3. PRACTICE CHALLENGES ---");
        
        // CHALLENGE A: Extract the last character of any string.
        String word = "Java";
        // AP Method: Use substring(length - 1)
        String lastChar = word.substring(word.length() - 1); [cite: 67]
        System.out.println("Last char of 'Java': " + lastChar);

        // CHALLENGE B: Truncation Trick (Common MCQ trap)
        // In Java, integer division truncates. 
        int result = 7 / 2; // Returns 3, not 3.5! [cite: 125]
        System.out.println("7 / 2 = " + result);
    }
}