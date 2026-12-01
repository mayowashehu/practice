getSumOfPairsMatch();

function getSumOfPairsMatch(){
    const firstArray = [2, 4, 7, 1, 5];
    const secondArray = [8, 10, 6, 3];
    const target = 10;

    firstArray.forEach((first, firstIndex)=>{
        secondArray.forEach((second, secondIndex)=>{
            if(first + second === target){
            console.log(`${first} + ${second} (from firstArray[${firstIndex}] and secondArray[${secondIndex}])\n`)
            }
        })
    })



}