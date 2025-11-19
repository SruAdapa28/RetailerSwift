/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Product;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ayashakhan
 */
public class ProductDirectory {
    
    List<Product> productList;
    
    public ProductDirectory(){
        productList = new ArrayList<Product>();
        
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }
    
    public List<Product> addNewProduct(Product product){
    
        productList.add(product);
        return productList;
    }
    

    public Product findProduct(Product product) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
