package ru.sfedu.palindrome;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PalindromesTest {

    @Test
    void detectsPalindromesIgnoringCase() {
        assertTrue(Palindromes.isPalindrome("Казак"));
        assertTrue(Palindromes.isPalindrome("Шалаш"));
        assertTrue(Palindromes.isPalindrome("Level"));
    }

    @Test
    void rejectsShortWordsAndNonPalindromes() {
        assertFalse(Palindromes.isPalindrome("а"));
        assertFalse(Palindromes.isPalindrome("и"));
        assertFalse(Palindromes.isPalindrome("по"));
        assertFalse(Palindromes.isPalindrome("кот"));
        assertFalse(Palindromes.isPalindrome(null));
    }

    @Test
    void scansTextAndSortsUniquePalindromes() {
        String text = "Шалаш стоял у реки, а казак и ещё один КАЗАК смотрели на радар!";
        List<String> result = Palindromes.scan(text);
        assertEquals(List.of("казак", "радар", "шалаш"), result);
    }

    @Test
    void returnsEmptyListForBlankText() {
        assertTrue(Palindromes.scan("   , ! ? ").isEmpty());
        assertTrue(Palindromes.scan(null).isEmpty());
    }
}
