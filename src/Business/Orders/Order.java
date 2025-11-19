/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Orders;

import Business.Customer.Customer;
import Business.CustomerRelations.WorkQueue.WorkQueue;
import Business.Product.Product;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author ayashakhan
 */
public class Order {
    
    String ordername;
    String orderId;
    Customer customer;
    ArrayList<OrderItems> orderItems;
    float totalAmount;
    String shippingAddress;
    String addressType;
    static int count = 0 ;
    String paymentType;
    Status paymentStatus;
    Status deliveryStatus;
    private WorkQueue workQueue;

    public WorkQueue getWorkQueue() {
        return workQueue;
    }

    public void setWorkQueue(WorkQueue workQueue) {
        this.workQueue = workQueue;
    }

    public Order(Customer customer) {
        this.customer = customer;
        orderItems = new ArrayList<>();
        paymentStatus = Status.PendingPayment;
        deliveryStatus = Status.OrderRequested;
        workQueue = new WorkQueue();
        count += 1;
        this.orderId = "RMLU-ORD"+count;
    }
    
    
public enum Status{
        OrderRequested("Order process requested") {
        },InTransit("In Transit"){
        },Delivered("Order Delivered"){
 
        },Paid("Payment Successful"){

        },AwaitingPaymentApproval("Payment is awaiting approval from Finance Team."){

        },PendingPayment("Payment is not yet recieved."){
        
        };
        
        private String status;
        
        private Status(String status) {
            this.status = status;
        }
        public String getValue() {
            return status;
        }
        
        @Override
        public String toString(){
            return status;
        }
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public String getOrderId() {
        return orderId;
    }
    
    

    public String getAddressType() {
        return addressType;
    }

    public void setAddressType(String addressType) {
        this.addressType = addressType;
    }
    
    

    public String getOrdername() {
        return ordername;
    }

    public void setOrdername(String ordername) {
        this.ordername = ordername;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public float getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(float totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public ArrayList<OrderItems> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(ArrayList<OrderItems> orderItems) {
        this.orderItems = orderItems;
    }
    
    
    public void addNewOrderItem(Product product,int quantity){
    OrderItems orderItem=new OrderItems(product,quantity);
    orderItems.add(orderItem);
    }
    
    public OrderItems findProduct(Product product){
        for(OrderItems oi: this.getOrderItems()){
            if(oi.getProduct().equals(product)){
                return oi;
            }
        }
        return null;
    }

    public void deleteItem(OrderItems item) {
        this.orderItems.remove(item);
    }

    public Status getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(Status paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Status getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(Status deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    @Override
    public String toString() {
        return orderId;
    }
    
    


}
    
    
    
    

