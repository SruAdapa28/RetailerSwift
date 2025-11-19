/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business;

import Business.Customer.CustomerDirectory;
import Business.Enterprise.EnterpriseDirectory;
import Business.Orders.OrderDirectory;
import Business.Organization.OrganizationDirectory;
import Business.Product.ProductDirectory;

/**
 *
 * @author riyasingh
 */
public class Business {
    private static Business business;
    private EnterpriseDirectory enterpriseDirectory;
    private OrganizationDirectory organizationDirectory;
    private CustomerDirectory customerDirectory;
    private OrderDirectory orderDirectory;
    private ProductDirectory productDirectory;

    public static Business getInstance() {
        if (business == null) {
            business = new Business();
        }
        return business;
    }

    private Business() {
        enterpriseDirectory = new EnterpriseDirectory();
        organizationDirectory = new OrganizationDirectory();
        productDirectory = new ProductDirectory();
        orderDirectory = new OrderDirectory();
        customerDirectory = new CustomerDirectory();
    }

    public EnterpriseDirectory getEnterpriseDirectory() {
        return enterpriseDirectory;
    }

    public OrganizationDirectory getOrganizationDirectory() {
        return organizationDirectory;
    }    

    public OrderDirectory getOrderDirectory() {
        return orderDirectory;
    }

    public ProductDirectory getProductDirectory() {
        return productDirectory;
    }

    public CustomerDirectory getCustomerDirectory() {
        return customerDirectory;
    }
    
    
    
    
}
