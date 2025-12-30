package org.phamtra.filterdemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterDemo2 {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Tra", "Nang", "Ngoc", "ChoXucXich", "MeoMeo");
        List<String> longNames = new ArrayList<String>();

        //with stream
        for (String str : names) {
            if (str.length() > 6)
                longNames.add(str);
        }
        System.out.println(longNames);

        //with stream
        longNames = names.stream()
                .filter(str -> str.length() > 6)
                .collect(Collectors.toList());
        System.out.println(longNames);

        //with stream using forEach
        names.stream()
                .filter(str -> str.length() > 6)
//                .forEach(str -> System.out.println(str));
                .forEach(System.out::println);
    }
}
