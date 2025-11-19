/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.MarketPlace.WorkQueue;

import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class ProductWorkQueue {
       private ArrayList<ProductWorkRequest> workRequestList;

    public ProductWorkQueue() {
        workRequestList = new ArrayList<>();
    }

    public ArrayList<ProductWorkRequest> getWorkRequestList() {
        return workRequestList;
    }

   
    
}
