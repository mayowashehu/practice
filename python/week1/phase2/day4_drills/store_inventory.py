from product_class_modeling import Product

class StoreInventory:
    def __init__(self):
        self.store_inventory = {}

    def add_product(self, name, price, stock):
        if self.store_inventory.get(name):
            return "product alreday exists..."
        else:
            new_product = Product(name, stock, price)
            self.store_inventory.update({name: new_product})
            return self.store_inventory
    
    def update_stock_level(self, name, quantity):
        item = self.store_inventory.get(name)
        if item:
            return item.update_stock_level(quantity)
        else:
            return "no product with that name exists"
        

    def apply_discount_to_product(self, name, discount):
        item = self.store_inventory.get(name)
        if item:
            return item.apply_discount(discount)
        else:
            return "no product with that name exists"

    def print_all_products(self):
        count = 1
        for key in self.store_inventory.keys():
            item = self.store_inventory.get(key)
            print(f"PRODUCT-{count}\n")
            print(f"product name: \t{item.name}\n price: \t{item.price}\n Stock: \t{item.stock}\n\n")
            count+=1


my_store = StoreInventory()
my_store.add_product( name="Gucci", stock=10,price= 2000)
my_store.add_product(name="Versace", stock=15, price=2500)
my_store.add_product(name="Fendi", stock=20, price=28000)
my_store.add_product(name="Zara", stock=36, price=700)


print("PRINTING ALL PRODUCTS BEFORE ANY MODOFICATION... ")
my_store.print_all_products()


print("UPDATING PRODUT STOCKS NOW...")

print(my_store.update_stock_level("Versace", 50))
print(my_store.update_stock_level("Fendi", -10))
print(my_store.update_stock_level("Zara", -50))

print("APPLYING DISCOUNT TO GUCCI")

print(f"price after discount to gucci: {my_store.apply_discount_to_product("Gucci", 50)} ")

my_store.print_all_products()