package com.exercise.javapratice.dataStrutures;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.SequencedMap;


// LinkedHashMap extends HashMap
// Hashmap - does not guaranteed order, hash table, get and put O(1)
// LinkHashmap - Order ir gurantee, hash table, plus a linked list
class PlayingWithMapsTest {

    @Test
    void hashMap() {

        PlayingWithMaps playingWithMaps = new PlayingWithMaps();


        Assertions.assertEquals("Banana",playingWithMaps.hashMap().get("2"));
    }

    @Test
    void sequenceMap() {
        PlayingWithMaps playingWithMaps = new PlayingWithMaps();
        SequencedMap<String, Integer> sort = playingWithMaps.linkedHashMap();

        Assertions.assertEquals(2,sort.firstEntry().getValue());
    }

    @Test
    void treeMap() {
        PlayingWithMaps playingWithMaps = new PlayingWithMaps();
        SequencedMap<String, Integer> sort = playingWithMaps.treeMap();

        Assertions.assertEquals(2,sort.firstEntry().getValue());
    }
}