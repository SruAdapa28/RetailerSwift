/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Organization;

import Business.Role.PostpaidFacilitatorRole;
import Business.Role.Role;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class PostPayOrganization extends Organization{

    public PostPayOrganization() {
        super(Organization.Type.PostPay.getValue());
    }

    @Override
    public Type getType() {
        return Type.PostPay;
    }
    
    @Override
    public ArrayList<Role> getSupportedRoles() {
        ArrayList<Role> role = new ArrayList<>();
        role.add(new PostpaidFacilitatorRole());
        return role;
    }
    
}
