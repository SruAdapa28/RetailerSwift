/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Organization;

import Business.Role.PrepaidFacilitatorRole;
import Business.Role.Role;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class AdvancePayOrganization extends Organization{

    public AdvancePayOrganization() {
        super(Organization.Type.AdvancePay.getValue());

    }

    @Override
    public Type getType() {
        return Type.AdvancePay;
    }
    
    @Override
    public ArrayList<Role> getSupportedRoles() {
        ArrayList<Role> role = new ArrayList<>();
        role.add(new PrepaidFacilitatorRole());

        return role;
    }
    
}
