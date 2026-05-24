package com.hotel.booking.practice_s;

public class ReverseString {

    static void main(String[] args) {

        String s = "Ramesh";
        String rev ="";

        for(int i=s.length()-1; i>=0; i--){
            rev = rev+s.charAt(i);
        }
        System.out.println(rev);
    }
}
