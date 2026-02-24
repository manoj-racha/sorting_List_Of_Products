package org.example;
import java.util.*;
import java.util.function.Predicate;

public class ProductManager {
    private Map<Integer, Product> mpp = new HashMap<>();

    //To add pid and product in the map
    public void addProduct(Product p) {
        mpp.put(p.getId(), p);
        System.out.println();
        System.out.println("Product added to map");
    }

    public void displayProducts() {
        for (Map.Entry<Integer, Product> entry : mpp.entrySet()) {
            Product p = entry.getValue();
            System.out.println(p.getId() + " " + p.getName() + " " + p.getCost() + " " + p.getBrand() + " " + p.getCategory() + " " + p.getRating() + " " + p.getDiscountPercent());
        }
    }

    public void displayProductsList(Integer id, Product p){
        System.out.println(id+" "+p.getCost()+" "+p.getName()+" "+p.getBrand()+" "+p.getCategory()+" "+p.getRating()+" "+p.getDiscountPercent());

    }

    public void sortProductsByCostAsc() {
        List<Map.Entry<Integer, Product>> list = new ArrayList<>(mpp.entrySet());
//        Collections.sort(list, (o1, o2) -> Double.compare(o1.getValue().getCost(), o2.getValue().getCost()));
        Collections.sort(list, Comparator.comparing(e->e.getValue().getCost()));

        for(Map.Entry<Integer, Product> it:list){
            displayProductsList(it.getKey(),it.getValue());
        }
    }

    public void sortProductsByCostDesc(){
        List<Map.Entry<Integer, Product>> list = new ArrayList<>(mpp.entrySet());
//        Collections.sort(list,Comparator.comparing(e->e.getValue().getCost()));
        Collections.sort(list,(o1,o2)->Double.compare(o2.getValue().getCost(),o1.getValue().getCost()));

        for(Map.Entry<Integer, Product> it:list){
            displayProductsList(it.getKey(),it.getValue());
        }
    }

    public void sortProductsByDiscountAsc() {
        List<Map.Entry<Integer, Product>> list = new ArrayList<>(mpp.entrySet());
//        Collections.sort(list, (o1, o2) -> Double.compare(o1.getValue().getDiscountPercent(), o2.getValue().getDiscountPercent()));
        Collections.sort(list, Comparator.comparing(e->e.getValue().getDiscountPercent()));

        for(Map.Entry<Integer, Product> it:list){
            displayProductsList(it.getKey(),it.getValue());
        }
    }

    public void sortProductsByDiscountDesc(){
        List<Map.Entry<Integer, Product>> list = new ArrayList<>(mpp.entrySet());
//        Collections.sort(list,Comparator.comparing(e->e.getValue().getDiscountPercent()));
        Collections.sort(list,(o1,o2)->Double.compare(o2.getValue().getDiscountPercent(),o1.getValue().getDiscountPercent()));

        for(Map.Entry<Integer, Product> it:list){
            displayProductsList(it.getKey(),it.getValue());
        }
    }

    public void sortProductsByRatingAsc(){
        List<Map.Entry<Integer, Product>> list = new ArrayList<>(mpp.entrySet());
        Collections.sort(list,(o1,o2)->Integer.compare(o1.getValue().getRating(),o2.getValue().getRating()));
        Collections.sort(list,Comparator.comparingInt(o -> o.getValue().getRating()));
        for(Map.Entry<Integer, Product> it:list){
            displayProductsList(it.getKey(),it.getValue());
        }
    }

    public void filterProductsByName(String name){
//        List<Product> list = new ArrayList<>(mpp.values());
//
//        for(Product p:list){
//            if(p.getName().equalsIgnoreCase(name)){
//                System.out.println(p.getId()+" "+p.getCost()+" "+p.getName()+" "+p.getBrand()+" "+p.getCategory()+" "+p.getRating()+" "+p.getDiscountPercent());
//            }
//        }
//        Predicate mp = (mpp) -> mpp.values().getName() == name;
          List<Product> list = mpp.values().stream()
                  .filter((p)->p.getName().equals(name))
                  .toList();
        for(Product p:list){
            System.out.println(p.getId()+" "+p.getCost()+" "+p.getName()+" "+p.getBrand()+" "+p.getCategory()+" "+p.getRating()+" "+p.getDiscountPercent());
        }
    }

    public void filterProductsByBrand(String brand){
//        List<Product> list = new ArrayList<>(mpp.values());
//
//        for(Product p:list){
//            if(p.getBrand().equalsIgnoreCase(brand)){
//                System.out.println(p.getId()+" "+p.getCost()+" "+p.getName()+" "+p.getBrand()+" "+p.getCategory()+" "+p.getRating()+" "+p.getDiscountPercent());
//            }
//        }
        List<Product> list = mpp.values().stream()
                .filter((p)->p.getBrand().equals(brand))
                .toList();
    }

    public void filterProductsByCategory(String category){
//        List<Product> list = new ArrayList<>(mpp.values());
//
//        for(Product p:list){
//            if(p.getCategory().equalsIgnoreCase(category)){
//                System.out.println(p.getId()+" "+p.getCost()+" "+p.getName()+" "+p.getBrand()+" "+p.getCategory()+" "+p.getRating()+" "+p.getDiscountPercent());
//            }
//        }
        List<Product> list = mpp.values().stream()
                .filter((p)->p.getCategory().equals(category))
                .toList();
    }

    public void filterProductsByCostRange(double minCost,double maxCost){
//        List<Product> list = new ArrayList<>(mpp.values());
//
//        for(Product p:list){
//            if(p.getCost()>=minCost && p.getCost()<=maxCost){
//                System.out.println(p.getId()+" "+p.getCost()+" "+p.getName()+" "+p.getBrand()+" "+p.getCategory()+" "+p.getRating()+" "+p.getDiscountPercent());
//            }
//        }
        List<Product> list = mpp.values().stream()
                .filter((p) -> p.getCost() >= minCost && p.getCost() <= minCost)
                .toList();
    }
}
