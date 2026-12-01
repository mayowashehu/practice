console.log(removeArrayDupliacte());

function removeArrayDupliacte(){
    const arr = [1, 2, 4, 1, 2, 5];
    let uniqueArr =[];

    for(let array of arr){
        if(!uniqueArr.includes(array)){
            uniqueArr.push(array);
        }
    }

    return uniqueArr;
}