/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Enterprise;

import Business.Organization.ClientServiceOrganization;
import Business.Organization.Organization;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class CustomerRelationsEnterprise  extends Enterprise {
    
    public CustomerRelationsEnterprise() {
        super(Enterprise.Type.CustomerRelations.getValue());
    }
    
    public Type getType() {
        return Type.CustomerRelations;
    }

    @Override
    public ArrayList<Organization> getSupportedOrganizations() {
        ArrayList<Organization> org = new ArrayList<>();
        org.add(new ClientServiceOrganization());
        return org;
    }
    
}
