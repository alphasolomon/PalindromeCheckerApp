public class HardcorePallindromeResult {
    public static void main(String[] args) {

        // Hardcoded string literal
        String word = "madam";

        System.out.println("Palindrome Checker App - UC2");
        System.out.println("Checking word: " + word);

        // Reverse the string manually
        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        // Conditional check
        if (word.equals(reversed)) {
            System.out.println("Result: \"" + word + "\" is a palindrome.");
        } else {
            System.out.println("Result: \"" + word + "\" is NOT a palindrome.");
        }

        System.out.println("Program finished.");
    }
}
