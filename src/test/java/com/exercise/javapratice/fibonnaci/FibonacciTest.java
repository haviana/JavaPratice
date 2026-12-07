package com.exercise.javapratice.fibonnaci;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FibonacciTest {
    @Test
    void fibonacci_for_2_is_1(){

        Fibonacci fd = new Fibonacci();

        Assertions.assertEquals(1, fd.fibonacci(2));

    }

    @Test
    void fibonacci_for_3_is_5(){
        Fibonacci fd = new Fibonacci();

        Assertions.assertEquals(2, fd.fibonacci(3));
    }

    @Test
    void fibonacci_for_4_is_3(){

        Fibonacci fd = new Fibonacci();

        Assertions.assertEquals(3, fd.fibonacci(4));

    }

    @Test
    void fibonacci_for_3_is_5_recursive(){
        Fibonacci fd = new Fibonacci();

        Assertions.assertEquals(2, fd.fibonacciRecursive(3));
    }

    @Test
    void fibonacci_for_4_is_3_recursive(){

        Fibonacci fd = new Fibonacci();

        Assertions.assertEquals(3, fd.fibonacciRecursive(4));

    }

}
