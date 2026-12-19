const students = [];

function addStudentDetails(name, score, course) {
    if (score < 0 || score > 100){
        console.log("Score can not be less than 0 or greater than 100");
        return;
    }
    students.push({name, score, course});
    console.log("New student added succesfully");
}

function getTopScorers(minScore){
    if(minScore < 0 || minScore > 100){
        console.log("Score can not be less than 0 and score can not be greater tha 100");
        return;
    }
    let filteredStudents = students.filter((student)=> student.score > minScore);
    if(filteredStudents.length > 0){
        for(let student of filteredStudents){
            console.log(student);
        }
    }else{
        console.log("No top Scorer for the min Score threshold.");
        return;
    }
}


function groupStudentByCourse(course){
  let studentsByCourse =  students.filter((student)=> student.course.toLowerCase() === course.toLowerCase());

  if(studentsByCourse.length >= 1){
    for(let student of studentsByCourse){
        console.log(student);
    }
  }else{
    console.log("No student found for this course");
  }
}


addStudentDetails("Tommy", 67, "python");
addStudentDetails("Ghost", 77, "java");
addStudentDetails("Tariq", 53, "data science");
addStudentDetails("Angie", 83, "python");
addStudentDetails("Raymond", 81, "java");
addStudentDetails("Tasha", 75, "javascript");

console.log(students);

console.log("\n Top Scorers below\n");
getTopScorers(80);

console.log("\n Student By Corse below \n");
groupStudentByCourse("data science");
