package com.exercise.javapratice.dataStrutures;

import java.util.*;


// Fast Access: Proview O(1) time complexity for retrieval and insertion
// Hashing Function: Map keys to indices for quick value loopkups
// Key-Value Pairs: Stores elements as key-value pairs.
// Null Support: Allows null keys and values
// Unordered
// No Duplicate keys
// Thread-Unsafe
public class PlayingWithMaps {

    Map<String, String> hashMap() {
        Map<String, String> hashMap = new HashMap<>();

        //Insert Elements
        hashMap.put("1", "Apple");
        hashMap.put("2", "Banana");
        hashMap.put("3", "Cherry");
        hashMap.put("4", "Date");

        System.out.println("Interating using entrySet");

        for (Map.Entry<String, String> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            System.out.println(key + ": " + value);
        }

        //Iterate using Keyset()
        for (String set : hashMap.keySet()) {
            String value = hashMap.get(set);
            System.out.println(set + ": " + value);
        }

        // Iterate using Values()
        for (String key : hashMap.values()) {
            System.out.println(key + ": " + hashMap.get(key));
        }
        hashMap.values().forEach(System.out::println);

        hashMap.forEach((k, v) -> System.out.println(k + ": " + v));
        return hashMap;
    }

    SequencedMap<String, Integer> linkedHashMap() {
        SequencedMap<String, Integer> scores = new LinkedHashMap<>();
        scores.put("A",2 );
        scores.put("B",3 );
        scores.put("C",1 );
        scores.put("D",4 );
        return scores;
    }

    NavigableMap<String, Integer> treeMap() {

        NavigableMap<String, Integer> scores = new TreeMap<>();


        scores.put("C",2 );
        scores.put("D",3 );
        scores.put("E",1 );
        scores.put("F",4 );

        return scores;
    }
}
