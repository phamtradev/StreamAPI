package org.phamtra.streammethod;

import javax.swing.*;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMethodDemo5 {

    public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(2, 4, 1, 3, 7, 5, 9);

        //sort
        List<Integer> sortedList = list1.stream()
                .sorted()
                .collect(Collectors.toList());
//                .forEach(System.out::println);
        System.out.println(sortedList);

        List<Integer> reverseSortedList = list1.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(reverseSortedList);


        List<String> list2 = Arrays.asList("abc", "bcd", "cde", "edf", "fgh");
        list2.stream()
                .sorted()
                .collect(Collectors.toList())
                .forEach(System.out::println);

        list2.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList())
                .forEach(System.out::println);

    }

}
