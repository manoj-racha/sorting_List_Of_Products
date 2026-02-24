package org.example;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ProductManager ph = new ProductManager();
        ph.addProduct(new Product(101, "Laptop", 999.99, "Dell", "Electronics", 4, 10));
        ph.addProduct(new Product(102, "Smartphone", 799.99, "Apple", "Electronics", 5, 15));
        ph.addProduct(new Product(103, "Headphones", 199.99, "Sony", "Audio", 4, 20));
        ph.addProduct(new Product(104, "Smartwatch", 299.99, "Samsung", "Wearables", 4, 5));
        ph.addProduct(new Product(105, "Tablet", 499.99, "Microsoft", "Electronics", 4, 12));
        ph.addProduct(new Product(106, "Camera", 899.99, "Canon", "Photography", 5, 18));


        Scanner sc = new Scanner(System.in);
        while(true){

            System.out.println("Enter choice: 1-sort by cost(asc) 2-sort by cost(desc) 3-sort by discount(asc) 4-sort by discount(desc) 5-sort by rating(asc) 6-filter by name 7-filter by brand 8-filter by category 9-filter by min max cost 10-exit");
            int n = sc.nextInt();
            switch(n){
                case 1:
                    ph.sortProductsByCostAsc();
                    break;
                case 2:
                    ph.sortProductsByCostDesc();
                    break;
                case 3:
                    ph.sortProductsByDiscountAsc();
                    break;
                case 4:
                    ph.sortProductsByDiscountDesc();
                    break;
                case 5:
                    ph.sortProductsByRatingAsc();
                    break;
                case 6:
                    System.out.println("Enter name to filter:");
                    String name = sc.next();
                    ph.filterProductsByName(name);
                    break;
                case 7:
                    System.out.println("Enter brand to filter:");
                    String brand = sc.next();
                    ph.filterProductsByBrand(brand);
                    break;
                case 8:
                    System.out.println("Enter category to filter:");
                    String category = sc.next();
                    ph.filterProductsByCategory(category);
                    break;
                case 9:
                    System.out.println("Enter min and max cost:");
                    double minCost = sc.nextDouble();
                    double maxCost = sc.nextDouble();
                    ph.filterProductsByCostRange(minCost, maxCost);
                    break;
                case 10:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}