
const Users = [];

function addUser(id, name){
    if(Users.length > 0){
        for(let user of Users){
            if (user.id === id){
                console.log("User Id alreday taken");
                return;
            }
        }
    }

    Users.push({id, name, isActive: true});
    console.log("User added.");
}

function updateStatus(id, status){
    const user = Users.find((user) => user.id === id );
    if(!user){
        console.log("No user found!");
        return;
    }
    const formerStatus = user.isActive;
    user.isActive = status;
    const currentStatus = user.isActive;
    console.log(`${user.name} with the Id: ${user.id}. Status of: ${formerStatus} updated to : ${currentStatus}`);
}

addUser(1234, "Dembe");
addUser(2345, "Raymond");
addUser(3456, "Lizzy");
addUser(4567, "Harold");
addUser(5678, "Aram");
addUser(6789, "Donald");

console.log(Users);

updateStatus(8888, false);

updateStatus(1234, false);

console.log(Users)