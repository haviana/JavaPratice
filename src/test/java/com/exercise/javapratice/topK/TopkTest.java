package com.exercise.javapratice.topK;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TopkTest {

//Given an integer array and an integer k, return the k most frequest elements

    @Test
    public void testTopK() {
        Integer[] arr = new Integer[]{1, 1,2,2,2, 3, 4, 5, 6, 7, 8, 9, 10};
        Topk topk = new Topk();
        Assertions.assertArrayEquals(new Integer[]{2,1},topk.kmost(arr,2));
    }

}
