package com.hotel.booking.practice_s;

import java.util.Arrays;

public class RightShift {

    int[] solve(int[] arr) {

        int n = arr.length;

        int last = arr[n - 1];

        for (int i = n - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        arr[0] = last;

        return arr;
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 3, 1, 5, 4};

        RightShift r = new RightShift();

        int[] result = r.solve(arr);

        System.out.println(Arrays.toString(result));
    }
}
