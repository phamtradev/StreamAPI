package org.phamtra.filterdemo;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterDemo3 {
    public static void main(String[] args) {

        List<String> words = Arrays.asList("tra", null, "nang", "ngoc", "meomeo", null, "choxucxich");
        List<String> result = new ArrayList<String>();

        //without stream
        for (String w : words) {
            if (w != null)
                result.add(w);
        }
        System.out.println(result);

        //with stream
        result = words.stream()
                .filter(w -> w != null)
                .collect(Collectors.toList());
        System.out.println(result);

        //with stream using forEach
        words.stream()
                .filter(w -> w != null)
//                .forEach(w -> System.out.println(w));
                .forEach(System.out::println);
    }
}
