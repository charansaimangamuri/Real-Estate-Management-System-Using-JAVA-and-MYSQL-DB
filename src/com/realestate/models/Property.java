/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.realestate.models;

/**
 *
 * @author CHARAN
 */
public class Property {
    private int id;
    private String address;
    private String price;
    private String type; // e.g., Apartment, House
    private Boolean isAvailable;

    public Property(int id, String address,String price, String type,Boolean isAvailable) {
        this.id = id;
        this.address = address;
        this.price = price;
        this.type = type;
        this.isAvailable = isAvailable;
    }
    public int getID()
    {
        return id;
    }
    public String getaddress()
    {
        return address;
    }
    public String getprice()
    {
        return price;
    }
    public String gettype()
    {
        return type;
    }
    public Boolean getisavailable()
    {
        return isAvailable;
    }
}
