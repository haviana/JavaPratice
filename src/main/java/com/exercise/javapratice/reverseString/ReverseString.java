package com.exercise.javapratice.reverseString;

public class ReverseString {

    String reverseString(String s){
        char[] c = s.toCharArray();

        StringBuilder sBuilder = new StringBuilder();
        for (int i = c.length-1 ; i >=0; i--) {
                sBuilder.append(c[i]);
        }
        return sBuilder.toString();
    }

}
