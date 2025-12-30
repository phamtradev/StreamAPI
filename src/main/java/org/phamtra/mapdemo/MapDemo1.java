package org.phamtra.mapdemo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo1 {
    public static void main(String[] args) {

        List<String> vehicles = Arrays.asList("bus", "car", "bike", "train", "plane");
        List<String> vehiclesListinUpperCase = new ArrayList<String>();

        //without using stream - map
        for (String name : vehicles) {
            vehiclesListinUpperCase.add(name.toUpperCase());
        }

        System.out.println(vehiclesListinUpperCase);

        //with stream - map
        vehiclesListinUpperCase = vehicles.stream()
                .map(name -> name.toUpperCase())
                .collect(Collectors.toList());

        System.out.println(vehiclesListinUpperCase);

        //with stream - map using forEach
        vehicles.stream()
                .map(name -> name.toUpperCase())
//                .forEach(name -> System.out.println(name));
                .forEach(System.out::println);


    }
}
