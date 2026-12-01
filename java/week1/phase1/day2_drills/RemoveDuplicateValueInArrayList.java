import java.util.Scanner;
import java.util.ArrayList;

public class RemoveDuplicateValueInArrayList {
    static Scanner input = new Scanner(System.in);
    static ArrayList<Integer> uniqueNumbers = new ArrayList<>();
    public static ArrayList<Integer> RemoveDuplicate(){
        ArrayList<Integer> numbers = new ArrayList<>();
        System.out.print("Enter six integers with ateast a dupliacte: ");

        for (int index =0; index < 6; index++){
            int digits = input.nextInt();
            numbers.add(digits);
        }

        for (int number: numbers){
           if(!uniqueNumbers.contains(number)){
            uniqueNumbers.add(number);
           }
        }
        return uniqueNumbers;
    }
    
    public static void main(String[] args){
        System.out.println(RemoveDuplicate());
    }
}
