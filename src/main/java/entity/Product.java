/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entity;
/**
 *Ensure the Derby database contains a table named 'product' with the following structure: product_id, product_name,
 * product_description, product_color, product_size, and product_price.
 * @author Gokhan
 */
public class Product
{
    private int product_id;
    private String product_name;
    private String product_description;
    private String product_color;
    private String product_size;
    private String product_price;

    public Product(int product_id, String product_name, String product_description, String product_color,  String product_size, String product_price)
    {
        this.product_id = product_id;
        this.product_name = product_name;
        this.product_description = product_description;
        this.product_color = product_color;
        this.product_size = product_size;
        this.product_price = product_price;
    }

    public Product(){

    }
    public int getProduct_id() {
        return product_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public String getProduct_description() {
        return product_description;
    }

    public String getProduct_color() {
        return product_color;
    }
    public String getProduct_size() {
        return product_size;
    }
    public String getProduct_price() {
        return product_price;
    }

    @Override
    public String toString() {
        return "Product{" + "ID=" + product_id + ", Name=" + product_name + ", description=" + product_description + ", color=" + product_color + ", size=" + product_size + ", price=" + product_price + '}';
    }
    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public void setProduct_description(String product_description) {
        this.product_description = product_description;
    }

    public void setProduct_color(String product_color) {
        this.product_color = product_color;
    }
    public void setProduct_size(String product_size) {
        this.product_size = product_size;
    }
    public void setProduct_price(String product_price) {
        this.product_price = product_price;
    }
}
