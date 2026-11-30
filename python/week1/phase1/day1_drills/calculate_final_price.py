def calculate_final_price (base_price, tax_rate, discount_percent=0):
    total_price = base_price + tax_rate
    discount = total_price * (discount_percent / 100)
    total = total_price - discount
    return round(total)
   # return Math.floor(total)

result = calculate_final_price(20000, 1000, 10);
print(result)
