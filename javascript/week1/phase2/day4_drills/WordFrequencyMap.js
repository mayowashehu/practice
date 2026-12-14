console.log(mapWordFreq("Javascript is a very fun language powerful javascript is powerful "));

function mapWordFreq(sentence){
    const wordsObj ={}
    let words = sentence.toLowerCase().split(" ");
    for(let word of words){
        if(Object.keys(wordsObj).includes(word)){
            wordsObj[word] +=1;
        }else{
            wordsObj[word] = 1
        }
    }

    return wordsObj;
}