package com.exercise.javapratice.mergearray;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeSortArray {
    public int[] sortTwoArrays(int[] array1, int[] array2){

        return IntStream.concat(Arrays.stream(array1), Arrays.stream(array2)).sorted().toArray();
    }

}
