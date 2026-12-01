
public class SumOfPairsToTarget {
  
    static void checkMatchPairs (){
        int[] firstArray = {2, 4, 7, 1, 5};
        int[] secondArray = {8, 6, 3};

        int target = 10;
        int firstPair = 0;
        int secondPairIndex = 0;

        for (int index = 0; index < firstArray.length; index++){
            firstPair = firstArray[index];
            secondPairIndex =0;
            for(int number: secondArray){
                if(firstPair + number == target){
                    System.out.printf("%d + %d (from firstArray[%d] and secondArray[%d])%n", firstPair, number, index, secondPairIndex);
                }
                secondPairIndex+=1;
            }
        }
    }
    
    public static void main(String[] args){
        checkMatchPairs();
    }
}
