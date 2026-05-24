package com.hotel.booking.singleton;



/*
EAGAR initialization
 */
public class DatabaseConnectionV2 {

    private static DatabaseConnectionV2 bdc = new DatabaseConnectionV2();


    private String url;
    private int portNo;
    private String userName;
    private String password;

    public  static DatabaseConnectionV2 getInstance(){
        return bdc;
    }


}
