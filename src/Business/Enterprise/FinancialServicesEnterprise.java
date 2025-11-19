/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Enterprise;

import Business.Organization.AdvancePayOrganization;
import Business.Organization.Organization;
import Business.Organization.PostPayOrganization;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class FinancialServicesEnterprise extends Enterprise {
    
    public FinancialServicesEnterprise() {
        super(Enterprise.Type.FinancialServices.getValue());
    }

    public Type getType() {
        return Type.FinancialServices;
    }
    
    @Override
    public ArrayList<Organization> getSupportedOrganizations() {
        ArrayList<Organization> org = new ArrayList<>();
        org.add(new PostPayOrganization());
        org.add(new AdvancePayOrganization());

        
        return org;
    }
    
}
