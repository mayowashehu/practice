
public class AdjacentSeat {
    static void printEmptySeat(){
        int[][] seats = {
            {1, 0, 0, 1, 1}, 
            {0, 1, 0, 1, 0}, 
            {0, 0, 0, 1, 0},
            {1, 1, 1, 0, 0}  
        };
        int row = 0;

        for (int[] seatRow : seats){
            for(int index = 0; index < seatRow.length; index++){
                    if (index + 1 < seatRow.length && seatRow[index] == 0 && seatRow[index + 1] == 0){
                        System.out.printf( "Adjacent empty seats at Row %d.%nSeats: %d and %d%n", row,index, index + 1 );
                    }
            }
            row++;
        }

    }

    public static void main(String[] args){

        printEmptySeat();
    }
}
