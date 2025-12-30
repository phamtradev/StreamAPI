package org.phamtra.mapdemo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo2 {
    public static void main(String[] args) {

        List<String> vehicles = Arrays.asList("bus", "car", "bike", "train", "plane");

        //without using stream - map
        for (String name : vehicles) {
            System.out.println(name.length());
        }

        //with stream - map using forEach
        vehicles.stream()
                .map(name -> name.length())
                .forEach(System.out::println);
    }
}
