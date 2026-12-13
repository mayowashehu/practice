public class ProductManagement {
    
    public static void main(String[] args){
        Product product1 = new Product("Gucci", 2, 20000);
        product1.setName("Cana");
        System.out.println("Product 1 Name: " + product1.getName());
        System.out.println("Product 1 Price: " + product1.getPrice());
        
        product1.updateStocks(5);
        System.out.println("Product 1 Updated Stock: " + product1.getStock());

        Product product2 = new Product("Versace", 2, 20000);
        product2.setPrice(70000.50);
        System.out.println("Product 2 Original Price: " + product2.getPrice());
        System.out.println("Product 2 Price after 20% discount: " + product2.applyDiscount(20));
    }
}
