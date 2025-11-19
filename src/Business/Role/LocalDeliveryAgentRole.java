/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Role;

import Business.Business;
import Business.Enterprise.Enterprise;
import Business.Organization.LocalDispatchOrganization;
import Business.Organization.Organization;
import Business.Organization.StoreOrganisation;
import Business.UserAccount.UserAccount;
import UserInterface.LogisticsUnit.LocalDispatchJPanel;
import UserInterface.MarketPlace.StoreManagerJPanel;
import javax.swing.JPanel;

/**
 *
 * @author riyasingh
 */
public class LocalDeliveryAgentRole extends Role{

    public LocalDeliveryAgentRole() {
        this.type = RoleType.LocalDeliveryAgent;
    }
    
    

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account, Organization organization, Business business) {
        this.type = RoleType.LocalDeliveryAgent;
        return new LocalDispatchJPanel(userProcessContainer, account, (LocalDispatchOrganization) organization, business);

    }
    
}
