/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.productmanager;

/**
 *
 * @author sambh
 */
public class ProductManager {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
    
    
    public double calculateDiscount(double price, double discountPercent) {
        return price - (price * discountPercent / 100);
} 
    
}

