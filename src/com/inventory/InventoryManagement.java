package com.inventory;

import java.util.Scanner;
import java.io.IOException;

public class InventoryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventoryServiceImpl service;
        try {
            service = new InventoryServiceImpl(sc);
        }
        catch(IOException | ClassNotFoundException e) {
            System.out.println("Unable to Load Inventory Data");
            sc.close();
            return;
        }
        int choice = 0;
        do {

           System.out.println();
            System.out.println("======================================");
            System.out.println("     INVENTORY MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Display All Products");
            System.out.println("6. Add Stock");
            System.out.println("7. Sell Product");
            System.out.println("8. Low Stock Alert");
            System.out.println("9. Calculate Inventory Value");
            System.out.println("10. Exit");
            System.out.println("======================================");
            System.out.println("Enter Your Choice");
            try {
                choice = Integer.parseInt(sc.nextLine());
                switch(choice) {
                    case 1:
                        service.addProduct();
                        break;
                    case 2:
                        service.searchProduct();
                        break;
                    case 3:
                        service.updateProduct();
                        break;
                    case 4:
                        service.deleteProduct();
                        break;
                    case 5:
                        service.displayAllProducts();
                        break;
                    case 6:
                        service.addStock();
                        break;
                    case 7:
                        service.sellProduct();
                        break;
                    case 8:
                        service.lowStockAlert();
                        break;
                    case 9:
                        service.calculateInventoryValue();
                        break;
                    case 10:
                        service.saveData();
                        System.out.println("Thank You");
                        break;
                    default:
                        System.out.println("Invalid Choice");
                }
            }
            catch(NumberFormatException e) {
                System.out.println("Please Enter Valid Number");
            }
            catch(ProductNotFoundException e) {
                System.out.println(e.getMessage());
            }
            catch(InsufficientStockException e) {
                System.out.println(e.getMessage());
            }
        }while(choice != 10);
        sc.close();
    }
}
