/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Enterprise;

import Business.Enterprise.Enterprise.Type;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author riyasingh
 */
public class EnterpriseDirectory {
    List<Enterprise> enterpriseList;
    
     public EnterpriseDirectory() {
        enterpriseList = new ArrayList<>();
    }

    public List<Enterprise> getEnterpriseList() {
        return enterpriseList;
    }

    public void setEnterprise(List<Enterprise> enterprise) {
        this.enterpriseList = new ArrayList<>();
    }
    
    public Enterprise createEnterprise(Type type){
        Enterprise enterprise = null;
        if (type.getValue().equals(Type.MarketPlace.getValue())){
            enterprise = new MarketPlaceEnterprise();
            enterpriseList.add(enterprise);
        }
        else if (type.getValue().equals(Type.CustomerRelations.getValue())){
            enterprise = new CustomerRelationsEnterprise();
            enterpriseList.add(enterprise);
        }else if (type.getValue().equals(Type.LogisticsUnit.getValue())){
            enterprise = new LogisticsUnitEnterprise();
            enterpriseList.add(enterprise);
        }else if (type.getValue().equals(Type.FinancialServices.getValue())){
            enterprise = new FinancialServicesEnterprise();
            enterpriseList.add(enterprise);
        }
        return enterprise;


    }

}
