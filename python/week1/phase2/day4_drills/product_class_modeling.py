class Product:
   
    count =0

    def __init__(self, name, stock, price):
        self.name = name
        self.stock = stock
        self.price = price
        Product.count+=1

    #Instance Methods
    def update_stock_level(self, quantity):
        if self.stock + quantity < 0:
            return f'Stock not enough to decrease up to {quantity}'
        self.stock+=quantity
        return self.stock

    def apply_discount(self, discount):
        if discount < 0 or discount > 100:
            return 'discount can not be less than 0 or greater than 100 percent'
        else:
            discount_amount =  self.price * (discount/100)
            discount_price = self.price - discount_amount
            self.price = discount_price
            return self.price

    #Class Methods
    @classmethod
    def get_product_count(cls):
        return cls.count


product1 = Product("Macbook pro", 3, 10000)
product2 = Product("Hp", 5, 5000)
product3 = Product("Dell", 2, 1000)
product4 = Product("Lenovo", 20, 100500)


#print(product1.name)
#print(product2.name)
#print(product3.name)
#print(product4.name)


#print(Product.get_product_count())


#print(f"product1 stock level after update: {product1.update_stock_level(500)}")


#print(f"product4 discount after 50% discount: {product4.apply_discount(50)}")



