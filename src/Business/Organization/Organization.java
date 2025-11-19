/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Organization;

import Business.CustomerRelations.WorkQueue.WorkQueue;
import Business.Enterprise.Enterprise;
import Business.FinancialServices.WorkQueue.PostpaidOrderWorkqueue;
import Business.FinancialServices.WorkQueue.PrepaidOrderRequestWorkQueue;
import Business.MarketPlace.WorkQueue.ProductWorkQueue;
import Business.Orders.WorkQueue.OrderWorkQueue;
import Business.Role.Role;
import Business.UserAccount.UserAccountDirectory;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public abstract class Organization {
    private String name;
    private UserAccountDirectory userAccountDirectory;
    private int organizationID;
    private ProductWorkQueue workQueue;
    static private OrderWorkQueue orderWorkQueue;
    private static int counter;
    private WorkQueue clientWorkQueue;

    public WorkQueue getClientWorkQueue() {
        return clientWorkQueue;
    }

    public void setClientWorkQueue(WorkQueue clientWorkQueue) {
        this.clientWorkQueue = clientWorkQueue;
    }

    
    public enum Type{
        Admin("Admin") {
            
        }, AdvancePay("Advanced Pay Organization"){

        }, ClientService("Client Service Organization"){
        
        }, InterShipping("Inter Shipping Organization"){

        }, PostPay("Post Pay Organization"){

        }, Store("Store Organisation"){

        }, Warehouse("Warehouse Organization"){

        }, LocalDispatch("Local Dispatch Organization"){

        };
        
        private String value;
        
        private Type(String value) {
            this.value = value;
        }
        public String getValue() {
            return value;
        }
        
    }

    public abstract Type getType();
    
    public Organization(String name) {
        this.name = name;
        userAccountDirectory = new UserAccountDirectory();
        workQueue = new ProductWorkQueue();
        orderWorkQueue = new OrderWorkQueue();
        clientWorkQueue = new WorkQueue();
        organizationID = counter;
        ++counter;   
    }
    
    public abstract ArrayList<Role> getSupportedRoles();
    
    public ProductWorkQueue getWorkQueue() {
        return workQueue;
    }

    public void setWorkQueue(ProductWorkQueue workQueue) {
        this.workQueue = workQueue;
    }

    public OrderWorkQueue getOrderWorkQueue() {
        return orderWorkQueue;
    }

    public void setOrderWorkQueue(OrderWorkQueue orderWorkQueue) {
        this.orderWorkQueue = orderWorkQueue;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UserAccountDirectory getUserAccountDirectory() {
        return userAccountDirectory;
    }

    public void setUserAccountDirectory(UserAccountDirectory userAccountDirectory) {
        this.userAccountDirectory = userAccountDirectory;
    }

    public int getOrganizationID() {
        return organizationID;
    }

    public void setOrganizationID(int organizationID) {
        this.organizationID = organizationID;
    }
    
    @Override
    public String toString(){
        return name;
    }
    
    
    
}
