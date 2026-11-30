
threshold = 7
leftCount = threshold
rightThreshold = 7;
rightCount =rightThreshold; 

def upperShape(threshold, leftCount, rightThreshold, rightCount, ):
    for rows in range(1, 8):
        space =1;
        while space <= rows:
            print(" ", end= "")
            space+=1;

        while threshold >= 1:
            print(threshold, end ="");
            threshold -= 1
        
        rightShape=2
        while rightShape <= rightThreshold:
            print(rightShape, end="");
            rightShape+=1
        
        print();
        leftCount -=1
        threshold=leftCount
        rightCount -=1
        rightThreshold = rightCount
        
        
upperShape(threshold, leftCount, rightThreshold, rightCount, );
