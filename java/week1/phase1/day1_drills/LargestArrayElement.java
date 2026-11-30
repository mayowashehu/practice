import java.util.Scanner;

public class LargestArrayElement {
    static  Scanner input =new Scanner(System.in);

    private static int Largest (){
        int [] numbers = new int[5];
        int largest = 0;
        System.out.println("Enter five integers: ");
        for (int index =0; index < numbers.length; index ++){
            numbers[index] = input.nextInt();
        }

        for (int number: numbers){
            if (number > largest){
                largest = number;
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int result = Largest();

        System.out.print("The Largest number in the array is: " + result);
        System.out.println();
    }
}
