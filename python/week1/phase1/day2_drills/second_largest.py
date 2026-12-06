collections = [11, 2, 4, 78, 99, 23]

def second_largest(collections):
    largest = collections[0]
    second_largest_number = 0
    for element in collections:
        if element > largest:
            largest = element
    for element in collections:
        if element < largest and element > second_largest_number:
            second_largest_number = element
    return second_largest_number


print(second_largest(collections))