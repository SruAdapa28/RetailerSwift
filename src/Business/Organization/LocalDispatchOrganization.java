/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Organization;

import Business.Role.LocalDeliveryAgentRole;
import Business.Role.Role;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class LocalDispatchOrganization extends Organization{

    public LocalDispatchOrganization() {
        super(Organization.Type.LocalDispatch.getValue());
    }
    
    @Override
    public Type getType() {
        return Type.LocalDispatch;
    }

    @Override
    public ArrayList<Role> getSupportedRoles() {
        ArrayList<Role> role = new ArrayList<>();
        role.add(new LocalDeliveryAgentRole());
        return role;
    }
    
}
