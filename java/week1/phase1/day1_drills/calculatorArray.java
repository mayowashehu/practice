import java.util.Scanner;

public class calculatorArray{
    public static void main(String[] args){
        int [][] calcuator = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        //calcuator[0][2] = 55;

        for(int[]rows: calcuator){
            for(int col : rows){
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
}
