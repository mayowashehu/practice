let passwordValiditity = {
    length: false,
    upperCase: false,
    lowerCase: false,
    containDigit: false,
}


const checkLength = (password) => password.length < 8 ? passwordValiditity.length = false : passwordValiditity.length = true; 

const checkDigit = (password)=> {
    for (let index = 0; index < password.length; index++){
        let character = password.charAt(index);
        if (character >= '0' && character <= '9'){
            return passwordValiditity.containDigit = true;
        }
    }
    return passwordValiditity.containDigit = false;
}

function checkUpperCase (password){
    for(let index = 0; index < password.length; index ++){
        let char = password[index];

        if(char >= 'A' && char <= 'Z' ){
            return passwordValiditity.upperCase = true;
        }
    }

    return passwordValiditity.upperCase = false;
}

function checklowerCase (password) {
    for (let char of password ){
        if (char >= 'a' && char <= 'z'){
            return passwordValiditity.lowerCase= true;
        }
    }
    return passwordValiditity.lowerCase = false;
}

function isValidPassword (password){
   checkLength(password);
    checkDigit(password);
    checkUpperCase(password);
    checklowerCase(password);
    return passwordValiditity;
}

function displayPasswordValidity (password){
  let passwordStatus = isValidPassword(password);
    const {length, upperCase, lowerCase, containDigit} = passwordStatus;

    if(length === false){
        return console.log("Password should be minimum of 8 and above!")
    }else if (upperCase === false){
         return console.log("Password should contain an UpperCase!");
    }else if (lowerCase === false){
        return console.log("Password should contain atleast a Lower Case!");
    }else if(containDigit === false){
        return console.log("Password should contain atleast a digit or more");
    }else{
        return console.log("Password is valid!");
    }
}

  displayPasswordValidity("aSsword1");

