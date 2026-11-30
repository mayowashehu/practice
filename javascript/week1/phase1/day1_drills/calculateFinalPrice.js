const response = calculateFinalPrice(10000, 250, 20);
console.log("Total price is: " + response);

function calculateFinalPrice(basePrice, taxRate, discountPercent = 0){
    let total = basePrice + taxRate;

    const discount = total * (discountPercent / 100);
    total -= discount;
    return total;
}