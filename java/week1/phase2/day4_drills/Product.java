 public class Product {
    private String name;
    private int stock;
    private  double price;

    // Main Constructor
    public Product(String name, int stock, double price){
        this.name = name;
        this.stock = stock;
        this.price = price;
    }

    // Setters constructors
    public void setName(String name){
      this.name = name;
    }

    public void setStock(int stock){
      this.stock = stock;
    }

    public void setPrice(double price){
      this.price = price;
    }
    
    // Getters Constructors
   public String getName(){
    return this.name;
   }

   public int getStock(){
    return this.stock;
   }

   public double getPrice(){
    return this.price;
   }

   // Methods
   public double applyDiscount (int discount){
    if (discount <= 0){
      System.out.println("Discount percentage should be greater than 0");
      return this.price;
    }else if(discount > 100){
      System.out.println("YOu can not give discount above 100%");
      return this.price;
    }
    System.out.println("Discount added");
    return this.price-= this.price *  (discount/100.0);
   }


   public int updateStocks(int stock){

      if(this.stock + stock < 0){
        System.out.println("Not enough Stock!");
        return this.stock;
      }
      this.stock+=stock;
      System.out.println("Stock updated succesfully to: " + this.stock);
      return this.stock;
   }
   
}
