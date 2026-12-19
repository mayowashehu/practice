
import java.util.ArrayList;

public class CampusAccessAndHonorsPortal{
    
    static ArrayList<StudentAccount> studentAccountsDB = new ArrayList<>();

    public static void addStudentDetails(String name, int Id, String course, int score){
        if(!studentAccountsDB.isEmpty()){
            for(StudentAccount student: studentAccountsDB){
                if(student.getStudentId() == Id){
                    System.out.println("User Id already taken");
                    return;
                }
            }
        }
        
        if (score < 0 || score > 100){
            System.out.println("Score cannot be less than 0 and can not be greater than 100");
            return;
        }

        StudentAccount currentStudent = new StudentAccount(name, Id, course, score);
        studentAccountsDB.add(currentStudent);
        System.out.println("User " + currentStudent.getStudentName() + " added!");
    }

    public static void flipStatusById(int studentId){
         boolean flipped= false;
        for(StudentAccount student : studentAccountsDB){
            if (student.getStudentId() == studentId){
                boolean Status=student.getActiveStatus();
                student.flipStatus();
                boolean currentStatus=student.getActiveStatus();
                System.out.printf("\n%s Active Status flipped to %b from %b\n",student.getStudentName(), currentStatus, Status );
                flipped = true;
                break;
            }
        }
        if(!flipped){
            System.out.println("student not found");
        }
    }

    public static void filterOutInActiveAccounts(){
        if(!studentAccountsDB.isEmpty()){
            boolean activePresent = false;
            System.out.printf("\n\t %-10s %-10s %-10s %-10s %-10s%n", "Name", "User-ID", "Status", "Score", "Course");
            for(StudentAccount student: studentAccountsDB){
                if(student.getActiveStatus() == true){
                    activePresent =true;
                    int studentId = student.getStudentId();
                    int score = student.getStudentScore();
                    String name = student.getStudentName();
                    String course = student.getStudentCourse();
                    boolean status = student.getActiveStatus();
                    System.out.printf("\t %-10s %-10d %-10b %-10d %-10s%n", name, studentId, status, score, course );
                }
            }
            if(!activePresent){
                System.out.println("\tNo active student found. Every one is in-active!");
            }
        }else{
            System.out.println("No users exists yet!");
        }
    }

    public static  ArrayList<StudentAccount> getQualifiedTopScorersPerCourse(String course){
        ArrayList<StudentAccount> qualifiedStudent = new ArrayList<>();
        if(!studentAccountsDB.isEmpty()){
            for(StudentAccount student : studentAccountsDB){
                if(student.getActiveStatus() && student.getStudentCourse().equalsIgnoreCase(course)){
                    qualifiedStudent.add(student);
                }
            }
        }
        return qualifiedStudent;
    }

    public static  ArrayList<StudentAccount> sortQualifiedTopScorersperCourse(String course){
        ArrayList<StudentAccount> qualifiedTopScorers = getQualifiedTopScorersPerCourse(course);
        if(!qualifiedTopScorers.isEmpty()){
            for(int index = 0; index < qualifiedTopScorers.size()-1; index ++){
                StudentAccount currentStudent = qualifiedTopScorers.get(index);
                int score = currentStudent.getStudentScore();
                int largestScore = score;

                for(int secondIndex = index+1; secondIndex < qualifiedTopScorers.size(); secondIndex++){
                    StudentAccount comparedStudent = qualifiedTopScorers.get(secondIndex);
                    int comparedScore = comparedStudent.getStudentScore();
                    if(comparedScore > largestScore){
                        StudentAccount tempStudent = qualifiedTopScorers.get(index);
                        qualifiedTopScorers.set(index, comparedStudent);
                        qualifiedTopScorers.set(secondIndex, tempStudent);
                        currentStudent = qualifiedTopScorers.get(index);
                        largestScore = currentStudent.getStudentScore();

                    }
                }
            }
        }
        return  qualifiedTopScorers;

    }

    public static void getActiveTopScorers(String course){
      ArrayList<StudentAccount> qualifiedTopScorers = sortQualifiedTopScorersperCourse(course);
      System.out.printf("\n\t %-10s %-10s %-10s %-10s %-10s %-10s%n","Rank", "Name", "User-ID", "Status", "Score", "Course");
      if(!qualifiedTopScorers.isEmpty()){
        for(int index =0; index < qualifiedTopScorers.size(); index++){
            StudentAccount student = qualifiedTopScorers.get(index);
            int score = student.getStudentScore();
            String name = student.getStudentName();
            int studentId = student.getStudentId();
            String studentCourse = student.getStudentCourse();
            boolean status = student.getActiveStatus();
            System.out.printf("\t %-10d %-10s %-10d %-10b %-10d %-10s%n", index+1, name, studentId, status, score, studentCourse );
        }
      }else{
        System.out.println("No qualified student for the course to display the top scorer rank.");
      }
    }
    public static void main(String[] args){
        addStudentDetails("Teslim", 1234, "python", 89);
        addStudentDetails("Ghost", 4567, "java", 77);
        addStudentDetails("Slick", 2345, "java", 92);
        addStudentDetails("Tommy", 3456, "javascript", 45);

        flipStatusById(1234);
        flipStatusById(3456);

        filterOutInActiveAccounts();

        getActiveTopScorers("java");
    }
}