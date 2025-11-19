/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package UserInterface;

import Business.Business;
import Business.ConfigureABusiness;
import Business.Customer.Customer;
import Business.Customer.CustomerDirectory;
import Business.UserAccount.UserAccount;
import Business.UserAccount.UserAccountDirectory;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JPanel;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author srujanaadapa
 */
public class LoginScreenTest {
    
    Business business;
    JPanel mainWorkArea;
    
    public LoginScreenTest() {
        
         business = ConfigureABusiness.configure();
        mainWorkArea = new javax.swing.JPanel();


        mainWorkArea.setLayout(new java.awt.CardLayout());
    }

    @Test
    public void authenticateCustomerSuccessTest() {
        
        ArrayList<Customer> customer= getCustomerData();
              
        LoginScreen loginScreen = new LoginScreen( mainWorkArea, business);
        Boolean result = loginScreen.authenticateCustomerLogin(customer.get(0).getUsername(), customer.get(0).getPassword(), Boolean.FALSE);
        Boolean expResult = false;
        
        assertNotEquals(expResult, result);   
    }
    
    @Test
    public void authenticateCustomerFailTest() {
        
        ArrayList<Customer> customer= getCustomerData();
              
        LoginScreen loginScreen = new LoginScreen( mainWorkArea, business);
        Boolean result = loginScreen.authenticateCustomerLogin(customer.get(1).getUsername(), customer.get(0).getPassword(), Boolean.FALSE);
        Boolean expResult = false;
        
        assertEquals(expResult, result);   
    }

    private ArrayList<Customer> getCustomerData() {
       String csvFilePath = "./src/resources/customers.csv"; 
       String line = "";
       String csvSplitBy = ","; 
         
       CustomerDirectory customerDirectory = business.getCustomerDirectory();
        try(BufferedReader br = new BufferedReader(new FileReader(csvFilePath))){
        while ((line = br.readLine()) != null) {
                String[] data = line.split(csvSplitBy);
                Customer customer = customerDirectory.addCustomer();
                customer.setName(data[0]);
                customer.setEmail(data[1]);
                customer.setContactNumber(data[2]);
                customer.setUsername(data[3]);
                customer.setPassword(data[4]);
                customer.setGender(data[5]);
            }
        
        } catch (IOException e) {
                System.out.println(e.getMessage());
        }
        
        return (ArrayList) customerDirectory.getListOfCustomer();
    }

    
}
