package com.exercise.javapratice.findduplicates;

import java.util.*;

public class FindDuplicate {

    public int[] getDuplicates(int[] arrayWithDup){
        if (arrayWithDup == null){
            return new int[]{};
        }

            Set<Integer> noDup = new LinkedHashSet<>();

        return Arrays.stream(arrayWithDup).filter(x -> !noDup.add(x)).distinct().toArray();
    }
}
