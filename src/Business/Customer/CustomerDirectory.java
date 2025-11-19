/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Customer;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author riyasingh
 */
public class CustomerDirectory {
      List<Customer> listOfCustomer;
      
      public CustomerDirectory() {
        this.listOfCustomer = new ArrayList<>();
    }

    public List<Customer> getListOfCourses() {
        return listOfCustomer;
    }

    public void setListOfCourses(List<Customer> listOfCourses) {
        this.listOfCustomer = listOfCourses;
    }
    
    public Customer addCustomer() {

        Customer customer=new Customer();
        listOfCustomer.add(customer);
        return customer;
    }
    
    public Customer addCustomer(String name, String username, String email, String password, Integer age, String contactNumber, String gender) {

        Customer customer=new Customer(name, username, email, password, age, contactNumber, gender);
        listOfCustomer.add(customer);
        return customer;
    }

    public List<Customer> getListOfCustomer() {
        return listOfCustomer;
    }

    public void setListOfCustomer(List<Customer> listOfCustomer) {
        this.listOfCustomer = listOfCustomer;
    }
    
    
      
      
}
