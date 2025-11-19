/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Organization;

import Business.Role.Role;
import Business.Role.WarehouseDispatcherRole;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class WarehouseOrganization extends Organization{

    public WarehouseOrganization() {
        super(Organization.Type.Warehouse.getValue());
    }

    @Override
    public Type getType() {
        return Type.Warehouse;
    }
    
    @Override
    public ArrayList<Role> getSupportedRoles() {
        ArrayList<Role> role = new ArrayList<>();
        role.add(new WarehouseDispatcherRole());
        return role;
    }
    
}
