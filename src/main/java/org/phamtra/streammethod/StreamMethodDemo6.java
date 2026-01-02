package org.phamtra.streammethod;

import java.util.HashSet;
import java.util.Set;

//anyMatch()
//allMatch()
//noneMatch()
public class StreamMethodDemo6 {

    public static void main(String[] args) {

        Set<String> fruits = new HashSet<String>();

        fruits.add("one apple");
        fruits.add("one banana");
        fruits.add("two grapes");
        fruits.add("two coconut");
        fruits.add("three mango");

        //anyMatch()
        boolean result = fruits.stream()
                .anyMatch(value -> {
                    return value.startsWith("one");
                });
        System.out.println(result);

        //allMatch()
        result = fruits.stream()
                .allMatch(value -> {
                    return value.startsWith("one");
                });
        System.out.println(result);

        //noneMatch()
        result = fruits.stream()
                .noneMatch(value -> {
                    return value.startsWith("aaa");
                });
        System.out.println(result);

    }

}
