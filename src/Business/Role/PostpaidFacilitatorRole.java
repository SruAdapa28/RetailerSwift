/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Role;

import Business.Business;
import Business.Enterprise.Enterprise;
import Business.Organization.AdvancePayOrganization;
import Business.Organization.Organization;
import Business.Organization.PostPayOrganization;
import Business.UserAccount.UserAccount;
import UserInterface.FinancialService.AdvancePayOrganizationJPanel;
import UserInterface.FinancialService.PostPayOrganizationJPanel;
import javax.swing.JPanel;

/**
 *
 * @author riyasingh
 */
public class PostpaidFacilitatorRole extends Role{

    public PostpaidFacilitatorRole() {
        this.type = RoleType.PostpaidFacilitator;
    }
    
    

    @Override
    public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account, Organization organization, Business business) {
        this.type = RoleType.PostpaidFacilitator;
        return new PostPayOrganizationJPanel(userProcessContainer, account, (PostPayOrganization) organization, business);
    }
    
}
