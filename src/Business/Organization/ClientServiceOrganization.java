/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Organization;

import Business.Role.CallCenterAgentRole;
import Business.Role.Role;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class ClientServiceOrganization extends Organization{

    public ClientServiceOrganization() {
        super(Organization.Type.ClientService.getValue());
    }
    
    @Override
    public Type getType() {
        return Type.ClientService;
    }

    @Override
    public ArrayList<Role> getSupportedRoles() {
        ArrayList<Role> role = new ArrayList<>();
        role.add(new CallCenterAgentRole());
        return role;
    }
    
}
