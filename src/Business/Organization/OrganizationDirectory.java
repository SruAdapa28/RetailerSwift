/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Organization;

import Business.Enterprise.Enterprise;
import Business.Organization.Organization.Type;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class OrganizationDirectory {
    
    private ArrayList<Organization> organizationList;

    public OrganizationDirectory() {
        this.organizationList = new ArrayList<>();
    }

    public ArrayList<Organization> getOrganizationList() {
        return organizationList;
    }
    
    public Organization createOrganizations(Type type){
        Organization organization = null;
//        organization.setName(name);

        if (type.getValue().equals(Type.Admin.getValue())){
            organization = new AdminOrganization();
            organizationList.add(organization);
        }
        else if (type.getValue().equals(Type.AdvancePay.getValue())){
            organization = new AdvancePayOrganization();
            organizationList.add(organization);
        }
        else if (type.getValue().equals(Type.ClientService.getValue())){
            organization = new ClientServiceOrganization();
            organizationList.add(organization);
        }
        else if (type.getValue().equals(Type.InterShipping.getValue())){
            organization = new InterShippingOrganization();
            organizationList.add(organization);
        }
        else if (type.getValue().equals(Type.LocalDispatch.getValue())){
            organization = new LocalDispatchOrganization();
            organizationList.add(organization);
        }
        else if (type.getValue().equals(Type.PostPay.getValue())){
            organization = new PostPayOrganization();
            organizationList.add(organization);
        }
        else if (type.getValue().equals(Type.Store.getValue())){
            organization = new StoreOrganisation();
            organizationList.add(organization);
        }
        else if (type.getValue().equals(Type.Warehouse.getValue())){
            organization = new WarehouseOrganization();
            organizationList.add(organization);
        }
        return organization;
    }

    public ArrayList<Organization> addOrganization(Organization org){
        organizationList.add(org);
        return organizationList;
    }
    
}
