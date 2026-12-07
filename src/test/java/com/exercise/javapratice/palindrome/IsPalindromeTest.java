package com.exercise.javapratice.palindrome;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class IsPalindromeTest {

    @Test
    public void isPalindrome() {
        IsPalindrome isPalindrome = new IsPalindrome();
        Assertions.assertTrue(isPalindrome.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    public void isPolindrome() {
        IsPalindrome isPalindrome = new IsPalindrome();
        Assertions.assertTrue(isPalindrome.isPolindrome("A man, a plan, a canal: Panama"));
    }
}
