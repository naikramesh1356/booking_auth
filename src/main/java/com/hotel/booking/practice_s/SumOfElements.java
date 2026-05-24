package com.hotel.booking.practice_s;

public class SumOfElements {

    int sum =0;

    int solve(int[] arr){
        for(int i=0; i<arr.length; i++){
            sum += arr[i];
        }
        return sum;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        SumOfElements s = new SumOfElements();

        int result = s.solve(arr);
        System.out.println(result);

    }


}
