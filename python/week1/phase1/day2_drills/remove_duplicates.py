collections = [11, 2, 2, 11, 3, 67, 23, 78, 99, 23]

def remove_dupliactes(collection):
    unique_collection =[]
    index =len(unique_collection)

    for element in collection:
        if element in unique_collection:
            continue
        unique_collection.append(element)   
    return unique_collection

print(remove_dupliactes(collections))


def remove_duplicates_without_new_array(collections):
    count =len(collections)
    index= 0
    for elements in collections:
        second_index = index + 1
        for element in collections:
            if elements == element:
                collections.pop(second_index)
                count-=1
                second_index-=1
            if second_index + 1 == count:
                print(second_index)
                second_index = second_index
            else:
                second_index+=1 
        index+=1
    return collections

print(remove_duplicates_without_new_array(collections))
