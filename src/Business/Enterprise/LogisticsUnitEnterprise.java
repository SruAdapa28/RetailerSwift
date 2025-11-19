/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Enterprise;

import Business.Organization.InterShippingOrganization;
import Business.Organization.LocalDispatchOrganization;
import Business.Organization.Organization;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class LogisticsUnitEnterprise extends Enterprise{

    public LogisticsUnitEnterprise() {
        super(Enterprise.Type.LogisticsUnit.getValue());
    }  
    
    public Type getType() {
        return Type.LogisticsUnit;
    }
    
    @Override
    public ArrayList<Organization> getSupportedOrganizations() {
        ArrayList<Organization> org = new ArrayList<>();
        org.add(new InterShippingOrganization());
        org.add(new LocalDispatchOrganization());
        return org;
    }

    
    
}
