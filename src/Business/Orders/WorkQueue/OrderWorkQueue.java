/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Orders.WorkQueue;

import Business.MarketPlace.WorkQueue.ProductWorkRequest;
import java.util.ArrayList;

/**
 *
 * @author srujanaadapa
 */
public class OrderWorkQueue {
       private ArrayList<OrderWorkRequest> workRequestList;

    public OrderWorkQueue() {
        workRequestList = new ArrayList<>();
    }

    public ArrayList<OrderWorkRequest> getWorkRequestList() {
        return workRequestList;
    }
}
