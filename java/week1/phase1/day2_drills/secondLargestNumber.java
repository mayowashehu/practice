import java.util.Scanner;


class secondLargestNumber {
    static Scanner input = new Scanner(System.in);
    static int [] findSecondLargestNumber(){
        int firstLargestNumber = 0;
        int secondLargestNumber = 0;
        int [] numbers = new int[5];
        int [] result = new int [2];
        System.out.print("Enter 5 integers: ");

        for(int index = 0; index < numbers.length; index ++){
            if(input.nextInt() < 0){
                System.out.println("Negative number is forbidden!");
                break ;
            }
            numbers[index] = input.nextInt();
        }

        firstLargestNumber = numbers[0];

        for(int number: numbers){
            if(number > firstLargestNumber){
                firstLargestNumber = number;
            }
        }

        for(int number: numbers){
            if(number < firstLargestNumber && number > secondLargestNumber){
                secondLargestNumber =number;
            }

        }
        result[0] = firstLargestNumber;
        result[1] = secondLargestNumber;
        return result;
    }

    public static void main(String[] args){
       int[] response = findSecondLargestNumber();
       for(int index =0; index < response.length; index ++){
            if (index == 0){
                System.out.println("First Largest Number: " + response[index]);
            }else{
                System.out.println("Second Largest Number is " + response[index]);
            }
       }
    }
    
}

