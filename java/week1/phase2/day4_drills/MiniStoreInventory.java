import java.util.HashMap;

public class MiniStoreInventory {

    static HashMap<String, Product> ProductDB = new HashMap<>();

    static void AddProduct(Product item){
        String productName = item.getName();
        if(ProductDB.containsKey(productName)){
            System.out.println("Product: " + productName + " already exists");
        }else{
            ProductDB.put(productName, item);
            System.out.println(productName + " added succesfully");
        }
    }

    static void RestockProduct(String name, int quantity){
        if(ProductDB.containsKey(name)){
            Product currentProduct = ProductDB.get(name);
            currentProduct.updateStocks(quantity);
        }else{
            System.out.println("Product not found!");
        }
    }

    static void applyDiscountToProduct(String name, int discount){
        if(ProductDB.containsKey(name)){
            Product currentProduct = ProductDB.get(name);
            currentProduct.applyDiscount(discount);
        }else{
            System.out.println("Product not found!");
        }
    }

    static void printAllProducts(){
        if(ProductDB.size() == 0){
            System.out.println("You do not have any product currently!");
        }else{
            System.out.printf("%-20s %15s %15s %n", "Product Name", "Price", "Stock");
            System.out.printf("%-25s \t %25s %n","==========>", "<===========");
            for(String key: ProductDB.keySet()){
                Product currentProduct = ProductDB.get(key);
                System.out.printf("%-20s %15.2f %15d %n", currentProduct.getName(), currentProduct.getPrice(), currentProduct.getStock());
            }
        }
    }
    
    public static void main(String[] args){
        Product product1 = new Product("Lataffa", 2, 230000.0);
         Product product2 = new Product("Versace", 5, 2500000.0);
          Product product3 = new Product("Louis Vuitton", 20, 50000.0);
           Product product4 = new Product("Lara", 7, 70000.0);
            Product product5 = new Product("Lataffa", 2, 230000.0);
        AddProduct(product1);
        AddProduct(product5);
        AddProduct(product2);
        AddProduct(product3);
        AddProduct(product4);
        RestockProduct("Lataffa", 20);
        RestockProduct("Lara", 20);
        applyDiscountToProduct("Louis Vuitton", 50);
        printAllProducts();


    }
}
