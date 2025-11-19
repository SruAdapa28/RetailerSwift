/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Organization;

import Business.Role.IntershippingAgentRole;
import Business.Role.Role;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class InterShippingOrganization extends Organization {

    public InterShippingOrganization() {
        super(Organization.Type.InterShipping.getValue());
    }
    
    @Override
    public Type getType() {
        return Type.InterShipping;
    }

    @Override
    public ArrayList<Role> getSupportedRoles() {
        ArrayList<Role> role = new ArrayList<>();
        role.add(new IntershippingAgentRole());
        return role;
    }
    
}
