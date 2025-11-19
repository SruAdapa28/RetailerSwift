/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Orders;

import Business.Product.Product;

/**
 *
 * @author ayashakhan
 */
public class OrderItems {
    Product product;
    int quantity;
    
    public OrderItems(Product product,int quantity){
    this.product=product;
    this.quantity=quantity;
          }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    @Override
    public String toString() {
        return this.product.toString(); //To change body of generated methods, choose Tools | Templates.
    }
}
