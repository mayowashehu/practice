const StudentAccount = [];

function addStudentAccount(id, name, score, course){
    if (score < 0 || score > 100){
        console.log("Score can not be less than 0 and score can not e greater than 100");
        return;
    }

    if(StudentAccount.length > 0){
        for(let student of StudentAccount){
            if(student.id === id){
                console.log("User Id a;reday taken");
                return;
            }
        }
    }

    StudentAccount.push({id, name, score, course, isActive: true});
}

function toggleAccountStatus(id){
   let student =  StudentAccount.find((student)=> student.id === id);
   if(student){
    student.isActive = !student.isActive;
    console.log("Status updated!");
   }
   return;
}

function filterOutInActiveAccount(){
    let activeStudents = StudentAccount.filter((student) => student.isActive === true);
    console.log(activeStudents);
    return;
}

function getActiveTopScorersByCourse(course){
    StudentAccount.filter((student)=>student.isActive === true && student.course.toLowerCase() === course.toLowerCase())
    .sort((a, b)=> b.score - a.score)
    .map((student)=> console.log(student));
}

addStudentAccount(1234, "tommy", 77, "devOps");
addStudentAccount(2345, "angie", 89, "CyberSecurity");
addStudentAccount(6666, "james", 82, "AI-enginerr");
addStudentAccount(9999, "brayden", 57, "backend");
addStudentAccount(7777, "tariq", 27, "backend");
addStudentAccount(8888, "cane", 67, "devOps");


toggleAccountStatus(1234);

filterOutInActiveAccount();

console.log("\n Active top scorers coming...\n");
getActiveTopScorersByCourse("backend");