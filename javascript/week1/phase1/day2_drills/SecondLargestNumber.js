const prompt = require('prompt-sync')();

console.log(GetSecondLargestNumber());

function GetSecondLargestNumber(){
    let numbers = [ ];
    let firstBiggestNumber = 0;
    let secondBiggestNuber = 0;
    for (let index = 0; index < 5; index++){
       const input =  Number(prompt("Enter five integers: "));
       numbers.push(input);
    }
    firstBiggestNumber = numbers[0];
    for (let index =0; index < numbers.length; index++ ){
        if(numbers[index] > firstBiggestNumber){
            firstBiggestNumber = numbers[index]
        }
    }

    for (let index = 0; index < numbers.length; index++){
        if(numbers[index] < firstBiggestNumber && numbers[index] > secondBiggestNuber){
            secondBiggestNuber = numbers[index];
        }
    }

    return secondBiggestNuber;
}