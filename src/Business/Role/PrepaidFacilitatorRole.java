/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Role;

import Business.Business;
import Business.Enterprise.Enterprise;
import Business.Organization.AdvancePayOrganization;
import Business.Organization.Organization;
import Business.Organization.StoreOrganisation;
import Business.UserAccount.UserAccount;
import UserInterface.FinancialService.AdvancePayOrganizationJPanel;
import UserInterface.MarketPlace.StoreManagerJPanel;
import javax.swing.JPanel;

/**
 *
 * @author riyasingh
 */
public class PrepaidFacilitatorRole extends Role{

    public PrepaidFacilitatorRole() {
        this.type = RoleType.PrepaidFacilitator;
    }
    
    

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account, Organization organization, Business business) {
        this.type = RoleType.PrepaidFacilitator;
        return new AdvancePayOrganizationJPanel(userProcessContainer, account, (AdvancePayOrganization) organization, business);
    }
    
}
