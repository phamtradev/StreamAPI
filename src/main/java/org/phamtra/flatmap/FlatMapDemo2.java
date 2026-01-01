package org.phamtra.flatmap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapDemo2 {

    public static void main(String[] args) {

        List<String> teamA = Arrays.asList("nam", "binh", "huy");
        List<String> teamB = Arrays.asList("hoa", "hao", "huynh");
        List<String> teamC = Arrays.asList("an", "beta", "bede");

        List<List<String>> playersInWorldCup = new ArrayList<List<String>>();
        playersInWorldCup.add(teamA);
        playersInWorldCup.add(teamB);
        playersInWorldCup.add(teamC);

        //without using stream flatmap
        for (List<String> team : playersInWorldCup) {
            for (String name : team) {
                System.out.println(name);
            }
        }

        //using stream flatmap
        List<String> name = playersInWorldCup.stream()
                .flatMap(pList -> pList.stream())
                .collect(Collectors.toList());
        System.out.println(name);
    }
}
