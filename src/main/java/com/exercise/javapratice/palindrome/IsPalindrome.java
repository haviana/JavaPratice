package com.exercise.javapratice.palindrome;

public class IsPalindrome {

    public boolean isPolindrome(String s) {

        String aux = s.toLowerCase().replaceAll("[^a-z]", "");

        for (int i = 0, j = aux.length() - 1; i < j; i++, j--) {
            if (aux.charAt(i) != aux.charAt(j))
                return false;
        }
        return true;
    }

    public boolean isPalindrome(String s) {
        String aux = s.toLowerCase().replaceAll("[^a-z0-9]", "");

        for (int i = 0, j = aux.length() - 1; i < j; i++, j--) {
            if (aux.charAt(i) != aux.charAt(j))
                return false;
        }
        return true;
    }
}
