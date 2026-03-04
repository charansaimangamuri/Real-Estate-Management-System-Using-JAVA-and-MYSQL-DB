/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.realestate.services;

import com.realestate.dao.PropertyDao;
import com.realestate.models.Property;
import java.util.List;

/**
 *
 * @author CHARAN
 */
public class PropertyService {
    private PropertyDao propertyDao;

    public PropertyService() {
        this.propertyDao = new PropertyDao();
    }

    public Property Properties(String address,String price,String type) {
        Property user = propertyDao.getPropertybyType(type);
        if (user != null && user.gettype().equals(type)) {
            return user;
        }
        return null;
    }

    public void addproperty(String address, String price,String type,Boolean isavailable) {
        Property property = new Property(0,address,price,type,isavailable);
        propertyDao.addProperty(property);
    }
}
