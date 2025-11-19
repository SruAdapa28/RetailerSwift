/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.FinancialServices.WorkQueue;

import Business.MarketPlace.WorkQueue.ProductWorkRequest;
import java.util.ArrayList;

/**
 *
 * @author ayashakhan
 */
public class PrepaidOrderRequestWorkQueue {
    
    private ArrayList<PrepaidOrderRequests> orderRequestWorkQueue;

    public PrepaidOrderRequestWorkQueue() {
        orderRequestWorkQueue = new ArrayList<>();
    }

    public ArrayList<PrepaidOrderRequests> getWorkRequestList() {
        return orderRequestWorkQueue;
    }
    
}
