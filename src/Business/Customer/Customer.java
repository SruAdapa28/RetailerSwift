/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Customer;

import javax.swing.ImageIcon;

/**
 *
 * @author riyasingh
 */
public class Customer {
    private String id ;
    private String name;
    private String username;
    private String email;
    private String password;
    private Integer age;
    private String contactNumber;
    private String gender;
     private ImageIcon logoImage;

    public ImageIcon getLogoImage() {
        return logoImage;
    }

    public void setLogoImage(ImageIcon logoImage) {
        this.logoImage = logoImage;
    }
     
     

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
    private static int count = 1;
    
    public Customer(){
            this.count += 1;
    }

    public Customer(String name, String username, String email, String password, Integer age, String contactNumber, String gender) {
        this.id = "CUST" + count;
        this.name = name;
        this.username = username;
        this.email = email;
        this.password = password;
        this.age = age;
        this.contactNumber = contactNumber;
        this.gender = gender;
        
        this.count += 1;
    }
    
    

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Customer.count = count;
    }
    
    
}
