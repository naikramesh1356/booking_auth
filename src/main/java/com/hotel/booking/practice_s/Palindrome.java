package com.hotel.booking.practice_s;




public class Palindrome {

    static void main(String[] args) {

        String s = "madam";

        String rev = "";

        for(int i=s.length()-1; i>=0; i--){

            rev = rev + s.charAt(i);
        }
        if(s.equals(rev)){
            System.out.println("it is palindrome");
        }else{
            System.out.println("It is not a palindrome");
        }
    }
}
