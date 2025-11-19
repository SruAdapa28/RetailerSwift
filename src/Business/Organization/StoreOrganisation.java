/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Organization;

import Business.Role.Role;
import Business.Role.StoreManagerRole;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class StoreOrganisation extends Organization {

    public StoreOrganisation() {
        super(Organization.Type.Store.getValue());
    }

    @Override
    public Type getType() {
        return Type.Store;
    }
    
    @Override
    public ArrayList<Role> getSupportedRoles() {
        ArrayList<Role> role = new ArrayList<>();
        role.add(new StoreManagerRole());
        return role;
    }
    
}
