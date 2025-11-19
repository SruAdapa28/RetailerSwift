/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Business.UserAccount;

import Business.Business;
import Business.ConfigureABusiness;
import Business.Organization.Organization;
import Business.Role.Role;
import java.util.ArrayList;
import static junit.framework.Assert.assertEquals;
import static junit.framework.Assert.fail;
import static org.junit.Assert.assertNotEquals;
import org.junit.Test;

/**
 *
 * @author srujanaadapa
 */
public class UserAccountDirectoryTest {
    
    Business business;
    
    public UserAccountDirectoryTest() {
        
        business = ConfigureABusiness.configure();
        
    }

    /**
     * Test of authenticateUser method, of class UserAccountDirectory.
     */
    @Test
    public void testAuthenticateUser() {
        System.out.println("authenticateUser");
        String username = "admin";
        String password = "admin1";
        Organization adminOrg = null;
        UserAccount result = null;
        
        ArrayList<Organization> orgList = business.getOrganizationDirectory().getOrganizationList();
        for(Organization org : orgList){
            if(org.getType().equals(Organization.Type.Admin)){
                adminOrg = org;
                break;
            }
        }
        if(adminOrg !=null){
            UserAccountDirectory instance = adminOrg.getUserAccountDirectory();
            result = instance.authenticateUser(username, password);
        }
        
        UserAccount expResult = null;
        
        assertNotEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    
}
