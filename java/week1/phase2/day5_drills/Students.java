public class Students{
    private String name;
    private int score;
    private String course;
    private static int count = 0;

    public Students(String name, int score, String course){
        this.name = name;
        this.score = score;
        this.course = course;
        count++;
        int studentCount = getCount();
        System.out.println("Number of students now is: " + studentCount);
    }

    
    public String getName(){
        return this.name;
    }

    public int getScore(){
        return this.score;
    }

    public String getCourse(){
        return this.course;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setScore (int score){
        this.score = score;
    }

    public void setCourse(String course){
        this.course = course;
    }
    
    public static int getCount(){
        return count;
    }
    
}