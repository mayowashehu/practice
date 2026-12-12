
transactions = []
pin = "0000"
balance = 0

def update_transaction_logs(type, amount, balance_after):
    if type != "withdraw" and type != "deposit":
        return "Invalid Transaction Type!" 
    entry = [type, amount, balance_after]
    transactions.append(entry)
    return True

def get_statement_of_account():
    return transactions

def get_transactions_based_on_threshold_amount(amount):
    new_transactions = []
    for transaction in transactions:
        if abs(transaction[1]) >= amount:
            new_transactions.append(transaction)
    return new_transactions

def create_user_pin(pin_value):
    success = False
    if pin_value == "0000":
        print("You can not set pin to default value : 0000. use another pin")
        return success
    elif len(pin_value) < 4 or len(pin_value) > 4:
        print("Pin can only be 4 digits")
        return success
    else:
        global pin 
        pin = pin_value
        success = True
        return success

def get_user_pin():
    return pin

def deposit(amount):
    if amount == 0:
        print("Your deposit should be more than 0")
        return False
    elif amount < 0:
        print("Your deposit cannot be less than or equal to 0")
        return False
    else:
        global balance
        balance+=amount
        response = update_transaction_logs("deposit", +amount, balance)
        if response != True:
            print("Error updating transaction logs...")
            return False
        print(f"Deposit of {amount} successful!\n")
        return True

def check_balance():
    return balance

def withdraw(amount):
    global balance
    if amount > balance:
        print("Insufficient Balance")
        return False
    elif amount == 0 or amount < 0:
        print("Withdraw amount should be more than 0")
        return False
    else:
        balance -= amount
        response = update_transaction_logs("withdraw", -amount, balance)
        if response != True:
            print("Error updating transaction logs...")
            return False
        print(f"Withdrawal of {amount} was succesful!\n")
        return True

def main():
    print("\t-----Welcome to your Atm Menu-----")
    print("You need to create pin to get access to the menu for transactions")
    pin_value = input("Enter your 4 digit pin. 0000 not accepted: ")
    res =create_user_pin(pin_value)
    while res == False:
        print("Invalid pin!");
        pin_value = input("Enter your 4 digit pin. 0000 not accepted: ")
        res =create_user_pin(pin_value)
    
    
    while res:
        print("\n\t-----Welcome to your Atm Menu-----\n")
        print("\t Enter choice to proceed\n")
        print("1. Deposit\t2. Withdraw\t3. Check Balance\t4. Get Transactions Logs\t5.Get Transaction Based on Threshold Amount\t 0.Exit\n")
        choice = input("Pick option: ")
        match choice:
            case '1':
                amount = float(input("Enter amount to deposit: "))
                deposit(amount)
            case '2':
                amount = float(input("Enter amount to withdraw: "))
                withdraw(amount)
            case '3':
                current_balance = check_balance()
                print(f"\n Balance = {current_balance} \n")
            case '4':
                transaction_logs= get_statement_of_account()
                print(f"\n\t----------Statement of Account--------------")
                print(f"Transaction Type \t Amount \t Balance After \n")
                for transaction in transaction_logs:
                    print(f"{transaction[0]} \t {transaction[1]} \t {transaction[2]}\n")
            case '5':
                threshold = float(input("Enter threshold amount: "))
                filtered_transaction = get_transactions_based_on_threshold_amount(threshold)
                print(f"\n\t----------Filtered Transactions of THreshold {threshold}--------------")
                print(f"Transaction Type \t Amount \t Balance After \n")
                for transaction in filtered_transaction:
                    print(f"{transaction[0]} \t {transaction[1]} \t {transaction[2]}\n")
            case '0':
                print("Goodbye ski....")
                return
            case _:
                print("Invalid option")

if __name__ == "__main__":
    main()

