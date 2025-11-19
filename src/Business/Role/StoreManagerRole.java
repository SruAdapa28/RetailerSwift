/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Role;

import Business.Business;
import Business.Enterprise.Enterprise;
import Business.Organization.Organization;
import Business.Organization.StoreOrganisation;
import Business.UserAccount.UserAccount;
import UserInterface.MarketPlace.StoreManagerJPanel;
import javax.swing.JPanel;

/**
 *
 * @author riyasingh
 */
public class StoreManagerRole extends Role{

    public StoreManagerRole() {
        this.type = RoleType.StoreManagerRole;
    }

    
    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account, Organization organization, Business business) {
        this.type = RoleType.StoreManagerRole;
        return new StoreManagerJPanel(userProcessContainer, account, (StoreOrganisation) organization, business);

    }
    
}
