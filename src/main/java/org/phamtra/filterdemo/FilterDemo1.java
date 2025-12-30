package org.phamtra.filterdemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FilterDemo1 {
    public static void main(String[] args) {

        List<Integer> numberList = Arrays.asList(10, 15, 20, 25, 30);
        List<Integer> evenNumbersList = new ArrayList<Integer>();

        //without stream
        for (int n : numberList) {
            if (n % 2 == 0)
                evenNumbersList.add(n);
        }
        System.out.println(evenNumbersList);

        //with stream
        evenNumbersList = numberList.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println(evenNumbersList);

        //with stream using forEach
        numberList.stream()
                .filter(n -> n % 2 == 0)
//                .forEach(n -> System.out.println(n));
                .forEach(System.out::println);
    }
}