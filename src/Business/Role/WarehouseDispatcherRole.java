/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Role;

import Business.Business;
import Business.Organization.Organization;
import Business.Organization.WarehouseOrganization;
import Business.UserAccount.UserAccount;
import UserInterface.MarketPlace.StoreManagerJPanel;
import UserInterface.MarketPlace.WarehouseDispatcherJPanel;
import javax.swing.JPanel;

/**
 *
 * @author riyasingh
 */
public class WarehouseDispatcherRole extends Role{

    public WarehouseDispatcherRole() {
        this.type = RoleType.WarehouseDispatcher;
    }
    
    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account, Organization organization, Business business) {
        this.type = RoleType.WarehouseDispatcher;
        return new WarehouseDispatcherJPanel(userProcessContainer, account, (WarehouseOrganization) organization, business);

    }
    
}
