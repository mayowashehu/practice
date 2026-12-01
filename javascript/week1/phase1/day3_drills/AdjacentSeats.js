getAdjacentEmptySeats();

function getAdjacentEmptySeats(){
    const seats = [
    [1, 0, 0, 1, 1],
    [0, 1, 0, 1, 0],
    [0, 0, 0, 1, 0],
    [1, 1, 1, 0, 0]
    ];


        seats.forEach((row, rowIndex)=>{
            row.forEach((col, colIndex)=>{
            if(colIndex + 1 < row.length && row[colIndex] === 0 && row[colIndex + 1] === 0){
            console.log(`Adjacent empty seats at Row ${rowIndex}.\nSeats: ${colIndex} and ${colIndex + 1}\n`);
         }
            })
        })
}