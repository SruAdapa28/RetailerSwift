/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Role;

import Business.Business;
import Business.Enterprise.Enterprise;
import Business.Organization.InterShippingOrganization;
import Business.Organization.LocalDispatchOrganization;
import Business.Organization.Organization;
import Business.UserAccount.UserAccount;
import UserInterface.LogisticsUnit.InterShippingJPanel;
import UserInterface.LogisticsUnit.LocalDispatchJPanel;
import javax.swing.JPanel;

/**
 *
 * @author riyasingh
 */
public class IntershippingAgentRole extends Role{

    public IntershippingAgentRole() {
        this.type = RoleType.IntershippingAgent;
    }
    
    

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account, Organization organization, Business business) {
        this.type = RoleType.IntershippingAgent;
        return new InterShippingJPanel(userProcessContainer, account, (InterShippingOrganization) organization, business);
    }
    
}
