/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Role;

import Business.Business;
import Business.Enterprise.Enterprise;
import Business.Organization.Organization;
import Business.UserAccount.UserAccount;
import javax.swing.JPanel;

/**
 *
 * @author riyasingh
 */
public abstract class Role {
    
    public enum RoleType {
        Admin("Admin"),
        CallCenterAgent("Call Center Agent Role"),
        IntershippingAgent("Inter-shipping Agent Role"),
        LocalDeliveryAgent("Local Delivery Agent Role"),
        PostpaidFacilitator("Post-paid Facilitator Role"),
        PrepaidFacilitator("Pre-paid Facilitator Role"),
        StoreManagerRole("Store Manager Role"),
        WarehouseDispatcher("Ware house Dispatcher Role");

        private String value;

        private RoleType(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        @Override
        public String toString() {
            return value;
        }
    }

    public RoleType type;
    
    public abstract JPanel createWorkArea(JPanel userProcessContainer, UserAccount account, Organization organization, Business business);

    @Override
    public String toString() {
        return (type != null) ? this.type.getValue() : this.getClass().getName();
    }

    
}
