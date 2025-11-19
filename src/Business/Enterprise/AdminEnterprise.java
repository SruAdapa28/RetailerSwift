/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Enterprise;

import Business.Organization.AdminOrganization;
import Business.Enterprise.Enterprise.Type;
import Business.Organization.Organization;
import Business.Role.AdminRole;
import Business.Role.Role;
import java.util.ArrayList;


/**
 *
 * @author riyasingh
 */
public class AdminEnterprise extends Enterprise{
    
    
    public AdminEnterprise() {
        super(Type.Admin.getValue());
    }
    
       
        public Type getType() {
            return Type.Admin;
        }

    @Override
    public ArrayList<Organization> getSupportedOrganizations() {
        ArrayList<Organization> organizations = new ArrayList<>();
       organizations.add(new AdminOrganization());
        return organizations; 
    }
}

