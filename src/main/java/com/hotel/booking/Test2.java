package com.hotel.booking;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test2 {

    //Write a program to find group the person on age and avg salary in that group ?
    //List<Person> people = List.of(
    //    new Person("Raghav", 25, 50000),
    //    new Person("Shashi", 30, 60000),
    //    new Person("Sachin", 25, 55000),
    //    new Person("Maven", 35, 70000),
    //    new Person("Java", 30, 65000)
    //);

    static void main() {
        List<Person> people = List.of(
            new Person("Raghav", 25, 50000),
            new Person("Shashi", 30, 60000),
            new Person("Sachin", 25, 55000),
            new Person("Maven", 35, 70000),
            new Person("Java", 30, 65000)
        );

        Map<Integer, Double> collect = people.stream()
                .collect(Collectors.groupingBy(Person::getAge,
                        Collectors.averagingDouble(Person::getSalary)));

        collect.forEach((age, avgSal) ->
                System.out.println("Age :" + age + "Salary :" + avgSal));

    }
}

@Data
@AllArgsConstructor
class Person {
    private String name;
    private double salary;
    private int age;
}
