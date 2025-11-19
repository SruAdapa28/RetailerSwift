/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business;

import Business.Customer.Customer;
import Business.Customer.CustomerDirectory;
import Business.Email.EmailService;
import Business.Email.EmailService2;
import Business.Enterprise.AdminEnterprise;
import Business.Organization.AdminOrganization;
import Business.Organization.Organization.Type;
import Business.Product.Product;
import Business.Product.ProductDirectory;
import Business.Role.AdminRole;
import Business.UserAccount.UserAccount;
import Business.UserAccount.UserAccountDirectory;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
//import com.github.javafaker.Faker;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author riyasingh
 */
public class ConfigureABusiness {
    public static Business configure() {
        
        Business business = Business.getInstance();
        
        AdminOrganization adminOrganization  = (AdminOrganization) business.getOrganizationDirectory().createOrganizations(Type.Admin);
        adminOrganization.getUserAccountDirectory().createUserAccount("admin", "admin", new AdminRole());
         
        business.getProductDirectory().addNewProduct(new Product("Banana", 40, 12));
        business.getProductDirectory().addNewProduct(new Product("Milk", 50, 4));
        business = getProductData(business);
        
//        Faker faker = new Faker();
//        business.getProductDirectory().addNewProduct(new Product(faker.food().fruit(), Float.valueOf(faker.commerce().price(10, 100)), faker.number().numberBetween(5, 20)));
//        business.getProductDirectory().addNewProduct(new Product(faker.book().title(), Float.valueOf(faker.commerce().price(10, 100)), faker.number().numberBetween(5, 20)));
//        business.getProductDirectory().addNewProduct(new Product(faker.food().vegetable(), Float.valueOf(faker.commerce().price(10, 100)), faker.number().numberBetween(5, 20)));
//        business.getProductDirectory().addNewProduct(new Product(faker.food().spice(), Float.valueOf(faker.commerce().price(10, 100)), faker.number().numberBetween(5, 20)));
//        business.getProductDirectory().addNewProduct(new Product(faker.food().sushi(), Float.valueOf(faker.commerce().price(10, 100)), faker.number().numberBetween(5, 20)));
//        business.getProductDirectory().addNewProduct(new Product(faker.food().ingredient(), Float.valueOf(faker.commerce().price(10, 100)), faker.number().numberBetween(5, 20)));
//        business.getProductDirectory().addNewProduct(new Product(faker.food().dish(), Float.valueOf(faker.commerce().price(10, 100)), faker.number().numberBetween(5, 20)));
//        business.getProductDirectory().addNewProduct(new Product(faker.food().toString(), Float.valueOf(faker.commerce().price(10, 100)), faker.number().numberBetween(5, 20)));
//        business.getProductDirectory().addNewProduct(new Product(faker.food().fruit(), Float.valueOf(faker.commerce().price(10, 100)), faker.number().numberBetween(5, 20)));
   
        
//        EmailService2 emailService = new EmailService2();
//        try {
//            emailService.sendMail();
//            System.out.println("email sent");
//     } catch (Exception ex) {
//            Logger.getLogger(ConfigureABusiness.class.getName()).log(Level.SEVERE, null, ex);
//        }

        business.getCustomerDirectory().addCustomer("sru", "sru", "adapas@gmail.com", "abc123", 23, "9872678222", "Female");
       
        return business;
    }

    private static Business getProductData(Business business) {
       String csvFilePath = "./src/resources/products.csv"; 
       String line = "";
       String csvSplitBy = ","; 
         
        ProductDirectory productDirectory = business.getProductDirectory();
        try(BufferedReader br = new BufferedReader(new FileReader(csvFilePath))){
        while ((line = br.readLine()) != null) {
                String[] data = line.split(csvSplitBy);
                productDirectory.addNewProduct(new Product(data[0], Float.valueOf(data[1]), Integer.valueOf(data[2])));
            }
        
        } catch (IOException e) {
                System.out.println(e.getMessage());
        }
        
        return business;
    }
    
}
