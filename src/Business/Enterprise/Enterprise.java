package Business.Enterprise;

import Business.Organization.Organization;
import Business.Organization.OrganizationDirectory;
import Business.Role.Role;
import Business.UserAccount.UserAccountDirectory;
import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author riyasingh
 */
public abstract class Enterprise {
    private String name;
    private OrganizationDirectory organizationDirectory;
    private UserAccountDirectory userAccountDirectory;
    private int enterpriseID;
    private static int counter;

    
    public enum Type{
        Admin("Admin") {
            
        }, MarketPlace("MarketPlace Enterprise"){

        }, CustomerRelations("Customer Relations Enterprise"){
        
        }, LogisticsUnit("Logistics Unit Enterprise"){

        }, FinancialServices("Financial Services Enterprise"){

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

    public Enterprise(String name) {
        this.name = name;
        organizationDirectory = new OrganizationDirectory();
        userAccountDirectory = new UserAccountDirectory();
        enterpriseID = counter;
        ++counter;
        
    }
    
    public abstract ArrayList<Organization> getSupportedOrganizations();
    
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public OrganizationDirectory getOrganizationDirectory() {
        return organizationDirectory;
    }

    public void setOrganizationDirectory(OrganizationDirectory organizationDirectory) {
        this.organizationDirectory = organizationDirectory;
    }
    
    public OrganizationDirectory addOrganization(Organization organization){
        this.organizationDirectory.getOrganizationList().add(organization);
        return organizationDirectory;
    }

    public int getEnterpriseID() {
        return enterpriseID;
    }

    public void setEnterpriseID(int enterpriseID) {
        this.enterpriseID = enterpriseID;
    }

    public UserAccountDirectory getUserAccountDirectory() {
        return userAccountDirectory;
    }

    public void setUserAccountDirectory(UserAccountDirectory userAccountDirectory) {
        this.userAccountDirectory = userAccountDirectory;
    }
    
    
    @Override
    public String toString() {
        return name;
    }
    
}
