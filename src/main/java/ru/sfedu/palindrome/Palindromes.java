package ru.sfedu.palindrome;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class Palindromes {
    private Palindromes() {
    }

    /** Слово-палиндром? Регистр не учитывается, слова короче 3 символов отсеиваются. */
    public static boolean isPalindrome(String word) {
        if (word == null) {
            return false;
        }
        String w = word.toLowerCase(Locale.ROOT);
        return w.length() > 2 && new StringBuilder(w).reverse().toString().equals(w);
    }

    /** Все слова-палиндромы текста: в нижнем регистре, без повторов, по алфавиту. */
    public static List<String> scan(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        return Arrays.stream(text.split("[^\\p{L}\\p{N}]+"))
                .filter(Palindromes::isPalindrome)
                .map(w -> w.toLowerCase(Locale.ROOT))
                .distinct()
                .sorted()
                .toList();
    }
}
