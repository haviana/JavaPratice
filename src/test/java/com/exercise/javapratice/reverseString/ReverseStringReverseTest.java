package com.exercise.javapratice.reverseString;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ReverseStringReverseTest {

    @Test
    void reverseString() {
        ReverseString reverseString = new ReverseString();
        Assertions.assertEquals("ALO",reverseString.reverseString("OLA"));
    }

    @Test
    void reverseString1() {
        ReverseString reverseString = new ReverseString();
        Assertions.assertEquals("ALO",reverseString.reverseString1("OLA"));
    }

    @Test
    void nulla() {
        ReverseString reverseString = new ReverseString();
        Assertions.assertEquals("",reverseString.reverseString1(null));
    }
}
