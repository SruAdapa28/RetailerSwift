/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Enterprise;

import Business.Organization.Organization;
import Business.Organization.StoreOrganisation;
import Business.Organization.WarehouseOrganization;
import java.util.ArrayList;

/**
 *
 * @author riyasingh
 */
public class MarketPlaceEnterprise extends Enterprise {

    public MarketPlaceEnterprise() {
        super(Enterprise.Type.MarketPlace.getValue());
    }
    
    public Type getType() {
        return Type.MarketPlace;
    }

    @Override
    public ArrayList<Organization> getSupportedOrganizations() {
        ArrayList<Organization> org = new ArrayList<>();
        org.add(new StoreOrganisation());
        org.add(new WarehouseOrganization());
        return org;
    }

    
    
    
}
