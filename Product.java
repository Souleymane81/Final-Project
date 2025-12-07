/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project_Final;

/*
 * Project Name: Inventory Management System
 * Author: Souleymane
 * Date: December 5, 2025
 * Description: This class represents a product with basic attributes.
 */

public class Product {

    // ===== Attributes (Placeholders) =====
    private String name;
    private int quantity;

    // ===== Constructors =====

    // Default constructor
    public Product() {
        this.name = "";
        this.quantity = 0;
    }

    // Parameterized constructor
    public Product(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    // ===== Getter and Setter Methods =====

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
