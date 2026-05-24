package com.hotel.booking.practice_s;

import java.util.HashSet;

public class FindDuplicateElements {

    static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 1};

        HashSet<Integer> set = new HashSet<>();
        for (int num :arr){
            if (!set.add(num)){
                System.out.println(num);
            }
        }
    }
}
