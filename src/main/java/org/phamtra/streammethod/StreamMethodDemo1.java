package org.phamtra.streammethod;

//distince()
//limit()
//count()

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMethodDemo1 {

    public static void main(String[] args) {

        List<String> vehiclesList = Arrays.asList("bus", "car", "bike", "bus", "car", "car", "bicycle");

        //distinct
        vehiclesList.stream()
                .distinct()
                .collect(Collectors.toList())
                .forEach(System.out::println);

        //count
        long count = vehiclesList.stream()
                .distinct()
                .count();
        System.out.println(count);

        //limit
        vehiclesList.stream()
                .limit(3)
                .collect(Collectors.toList())
                .forEach(System.out::println);


    }

}
