first_array = [8, 10, 6, 3]
second_array = [2, 4, 7, 1, 5]
target = 10;


for first_arr in range (0, len(first_array)):
    for second_arr in range(0, len(second_array)):
        if first_array[first_arr] + second_array[second_arr] == target:
            print(f" {first_array[first_arr]} + {second_array[second_arr]} (from firstArray[{first_arr}] and secondArray[{second_arr}])\n")
