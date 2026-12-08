package com.exercise.javapratice.topK;


import java.util.*;
import java.util.stream.IntStream;

//Frequent Elements
public class Topk {

//Given an integer array and an integer k, return the k most frequest elements

    Integer[] kmost(Integer[] arr, int k) {

        if (k == 0 || arr.length == 0) {
            return arr;
        }

        Map<Integer,Integer> frequency = new HashMap<>();

        for (int j : arr) {
            frequency.merge(j, 1, Integer::sum);
        }

        return frequency.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(k)
                .map(Map.Entry::getKey)
                .toArray(Integer[]::new);
    }

}
