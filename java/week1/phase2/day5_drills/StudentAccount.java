

public class StudentAccount {
    
    int studentId;
    String name;
    boolean isActive;
    String course;
    int score;
    public StudentAccount(String name, int studentId, String course, int score){
        this.studentId = studentId;
        this.name = name;
        this.isActive = true;
        this.course = course;
        this.score = score;
    }

    // Getters Methods

    public int getStudentId(){
        return this.studentId;
    }

    public String getStudentName(){
        return this.name;
    }

    public boolean getActiveStatus(){
        return this.isActive;
    }

    public String getStudentCourse(){
        return this.course;
    }

    public int getStudentScore(){
        return this.score;
    }


    // Helper method
    public boolean flipStatus (){
        return this.isActive = !isActive;
    }

}
