import java.util.ArrayList;

public class StudentRosterAndFiltering {

    static ArrayList<Students> StudentDB = new ArrayList<>();

    static boolean addStudentDetails(String name, int score, String course){
        if (score < 0 || score > 100){
            System.out.println("Score can not be less than 0 or greater than 100.");
            return false;
        }

        Students student = new Students(name, score, course);
        StudentDB.add(student);
        return true;
    }

    static ArrayList<Students> getTopScorers(int minScore){
        ArrayList<Students>TopScorers = new ArrayList<>();

        for(Students student: StudentDB){
            if (student.getScore() >= minScore){
                TopScorers.add(student);
            }
        }
        return TopScorers;
    }

    static void displayTopScorers (int minScore){
        ArrayList<Students> TopScorer =  getTopScorers(minScore);

        if (TopScorer.size() == 0){
            System.out.println("No student score upto or above this threshold.");
        }else{
            System.out.println("\n\t======> TOP SCORERS STUDENT ON " + minScore + " THRESHOLD <======\n");
            System.out.printf("\t %-10s %-10s %-10s %n", "Name", "Score", "Course");
        for(Students student: TopScorer){
            String name = student.getName();
            int score = student.getScore();
            String course = student.getCourse();
            System.out.printf("\t%-10s  %-10d %-10s %n", name, score, course);
        }
    }
    }
    
    static ArrayList<Students> groupStudentByCourse(String course){
          ArrayList<Students>studentsGroupedByCourse = new ArrayList<>();

        for(Students student: StudentDB){
            if (student.getCourse().toLowerCase().equals(course.toLowerCase())){
                studentsGroupedByCourse.add(student);
            }
        }
        return studentsGroupedByCourse;
    }

    static void displayStudentsGroupedByCourse(String course){
         ArrayList<Students> groupedStudents =  groupStudentByCourse(course);

        if (groupedStudents.size() == 0){
            System.out.println("No student is taking this course");
        }else{
            System.out.println("\n\t======> STUDENTS GROUPED FOR " + course + " <======\n");
            System.out.printf("\t %-10s %-10s %-10s %n", "Name", "Score", "Course");
        for(Students student: groupedStudents){
            String name = student.getName();
            int score = student.getScore();
            String StudentCourse = student.getCourse();
            System.out.printf("\t%-10s  %-10d %-10s %n", name, score, StudentCourse);
        }
    }
    }
    
    public static void main (String[] args){
       boolean student1 = addStudentDetails("Teslim", 87, "Python");
        boolean student2 = addStudentDetails("Victor", 65, "Java");
        boolean student3 = addStudentDetails("Favor", 55, "Javascript");
        boolean student4 = addStudentDetails("Micheal", 57, "Python");
        boolean student5 = addStudentDetails("Ibrahim", 65, "Javascript");
        boolean student6 = addStudentDetails("Basit", 44, "Data Science");

       displayTopScorers(97);
       displayStudentsGroupedByCourse("data science");


    }

}