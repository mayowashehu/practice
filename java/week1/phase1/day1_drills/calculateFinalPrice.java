public class calculateFinalPrice {

    public static int FinalPrice( int discountPercentage, int basePrice, int taxRate ){
        int totalPrice = basePrice + taxRate;
        int total = totalPrice;
        total -= total * discountPercentage/100;
        
        return total;
    }

     public static int FinalPrice(  int basePrice, int taxRate ){
     return  FinalPrice(0, basePrice, taxRate);
    }

    public static void main (String[] args){
        int taxRate = 250;
        int price = 5000;
        int discountPercentage = 10;
        int result = FinalPrice( price, taxRate);
        System.out.printf("Tax: %d%nPrice: %d%nDiscount: %d%nTotal: %d%n", taxRate, price, discountPercentage, result);
    } 

}