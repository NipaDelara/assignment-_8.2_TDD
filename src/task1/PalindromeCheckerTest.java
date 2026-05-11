package task1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PalindromeCheckerTest {

    @Test
    void testSimplePalindrome() {
        PalindromeChecker checker = new PalindromeChecker();

        assertTrue(checker.isPalindrome("radar"));
    }

    @Test
    void testPalindromeWithMixedCase() {
        PalindromeChecker checker = new PalindromeChecker();

        assertTrue(checker.isPalindrome("Madam"));
    }

    @Test
    void testPalindromeWithSpacesAndPunctuation() {
        PalindromeChecker checker = new PalindromeChecker();

        assertTrue(checker.isPalindrome("A man, a plan, a canal, Panama"));
    }

    @Test
    void testNonPalindrome() {
        PalindromeChecker checker = new PalindromeChecker();

        assertFalse(checker.isPalindrome("hello"));
    }

    @Test
    void testEmptyString() {
        PalindromeChecker checker = new PalindromeChecker();

        assertTrue(checker.isPalindrome(""));
    }
}