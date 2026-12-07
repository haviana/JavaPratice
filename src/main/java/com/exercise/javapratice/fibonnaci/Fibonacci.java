package com.exercise.javapratice.fibonnaci;

public class Fibonacci {
    public int fibonacci(int number) {
        if (number <= 1) {
            return number;
        }

        int prev0 = 0, prev1 = 1;

        for (int i = 2; i <= number; i++) {
            int recur = prev0 + prev1;
            prev0 = prev1;
            prev1 = recur;

        }
        return prev1;
    }

    public int fibonacciRecursive(int number) {

        if (number <= 1) {
            return number;
        } else
            return fibonacciRecursive(number - 1) + fibonacciRecursive(number - 2);
    }

}
