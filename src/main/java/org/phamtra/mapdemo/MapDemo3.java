package org.phamtra.mapdemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo3 {
    public static void main(String[] args) {

        List<Integer> numberList = Arrays.asList(2, 3, 4, 5);
        List<Integer> multipliedlist = new ArrayList<Integer>();

        //without using stream - map
        for (int number : numberList) {
            System.out.println(number * 3);
        }

        //with stream - map
        multipliedlist = numberList.stream()
                .map(number -> number * 3)
                .collect(Collectors.toList());
        System.out.println(multipliedlist);

        //with stream - map using forEach
        numberList.stream()
                .map(number -> number * 3)
//                .forEach(number -> System.out.println(number));
                .forEach(System.out::println);

    }
}
