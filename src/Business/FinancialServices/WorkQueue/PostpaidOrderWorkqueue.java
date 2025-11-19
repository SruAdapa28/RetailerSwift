/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.FinancialServices.WorkQueue;

import java.util.ArrayList;

/**
 *
 * @author ayashakhan
 */
public class PostpaidOrderWorkqueue {
    
    private ArrayList<PostpaidOrderRequest> orderRequestWorkQueue;

    public PostpaidOrderWorkqueue() {
        orderRequestWorkQueue = new ArrayList<>();
    }

    public ArrayList<PostpaidOrderRequest> getWorkRequestList() {
        return orderRequestWorkQueue;
    }
    
}
