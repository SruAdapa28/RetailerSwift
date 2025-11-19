/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Orders;

import java.util.ArrayList;

/**
 *
 * @author ayashakhan
 */
public class OrderDirectory {
    
    ArrayList<Order> orderList;
    
    public OrderDirectory(){
        orderList = new ArrayList<Order>();
        
    }

    public ArrayList<Order> getOrderList() {
        return orderList;
    }

    public void setOrderList(ArrayList<Order> orderList) {
        this.orderList = orderList;
    }
    
    public ArrayList<Order> addNewOrder(Order order){
    
        orderList.add(order);
        return orderList;
    }

    
}
