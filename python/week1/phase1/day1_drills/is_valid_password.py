
def check_length(password):
    count =0
    for ch in password:
        count = count + 1
    if count >= 8:
        return True
    else:
        return False

def check_upper_case(password):
    for char in password:
        if char >= 'A' and char <= 'Z':
            return True
    return False
                
        

def check_lower_case(password):
    for char in password:
        if char >= 'a' and char <= 'z':
            return True
    return False
                

def check_digits(password):
    for char in password:
        if char >= '0' and char <= '9':
            return True
    return False


def display_password_validity(password):
    if check_length(password) == False:
        return print(f"Password length must be minimum of 8 and above!")
    elif check_upper_case(password) == False:
        return print(f"Password must contain atleast an upper case!")
    elif check_lower_case(password) == False:
        return print(f"Password must contain atleast a lower case!")
    elif check_digits(password) == False:
        return print(f"Password must contain atleast a digit!")
    else:
        return print("Password is valid!!!")
    
    


display_password_validity("Password1")