package com.exercise.javapratice.mergearray;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MergeSortArrayTest {

   @Test
   void test_merge_sorted_array_test() {

       MergeSortArray mergeSortArray = new MergeSortArray();
        int[] array1= {1, 3, 5, 7}, array2 = {2,4,6,8};

       Assertions.assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8}, mergeSortArray.sortTwoArrays(array1, array2));

    }
}
