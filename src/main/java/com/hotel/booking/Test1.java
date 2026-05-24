package com.hotel.booking;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Test1 {
    static void main() {
        //Write a program to exclude given words from a given list.
        //
        //Given List: List<String> lines = Arrays.asList("demo", "test", "IBM", “test”);
        //

        List<String> lines = Arrays.asList("demo", "test", "IBM", "test");

        Set<String> exc = Set.of("test", "IBM");

        List<String> collect = lines.stream().filter(s -> !exc.contains(s)).collect(Collectors.toList());

        System.out.println(collect);
    }
}
