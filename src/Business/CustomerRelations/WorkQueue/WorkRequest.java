/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.CustomerRelations.WorkQueue;

import Business.Orders.Order;
import Business.UserAccount.UserAccount;
import java.util.Date;

/**
 *
 * @author riyasingh
 */
public class WorkRequest {
    private String message;
    private UserAccount receiver;
    private String status;
    private Order order;
    private Date requestDate;
    private Date resolveDate;
    private String testResult;

    public String getTestResult() {
        return testResult;
    }

    public void setTestResult(String testResult) {
        this.testResult = testResult;
    }

    public String getMessage() {
        return message;
    }

public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
    

    public void setMessage(String message) {
        this.message = message;
    }

   

    public UserAccount getReceiver() {
        return receiver;
    }

    public void setReceiver(UserAccount receiver) {
        this.receiver = receiver;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }

    public Date getResolveDate() {
        return resolveDate;
    }

    public void setResolveDate(Date resolveDate) {
        this.resolveDate = resolveDate;
    }
    @Override
    
    public String toString(){
        return this.message;
    }
    
    
}
