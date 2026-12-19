import java.util.ArrayList;

public class UserStatusManager {

    static ArrayList <User> usersDB = new ArrayList<>();

    public static void addUser (int Id, String name ){
        boolean taken = false;
        for(User user:usersDB){
            if (user.getUserId() == Id){
                System.out.println("User-ID alreday taken.");
                taken = true;
                break;
            }
        }
        if(!taken){   
         User newUser = new User(Id, name);
         usersDB.add(newUser);
         System.out.println("User added!");
        }   
    }

    public static void toggleActiveStatus(int Id) {
        boolean flipped= false;
        for(User user : usersDB){
            if (user.getUserId() == Id){
                boolean Status=user.getUserStatus();
                user.FlipStatus();
                boolean currentStatus=user.getUserStatus();
                System.out.printf("\n%s Active Status flipped to %b from %b\n",user.getUserName(), currentStatus, Status );
                flipped = true;
                break;
            }
        }
        if(!flipped){
            System.out.println("User not found");
        }
    } 

    public static void displayUsers(){
        if(usersDB.isEmpty()){
            System.out.println("No single user exists");
        }else{
            System.out.printf("\n\t %-10s %-10s %-10s", "Name", "User-ID", "Status\n");
            for(User user: usersDB){
                String name = user.getUserName();
                int Id = user.getUserId();
                boolean Status = user.getUserStatus();
                System.out.printf("\t%-10s %-10d %-10b\n", name, Id, Status);
            }
        }

    }
    
    public static void main(String[] args) {
        addUser(1234, "Slick");
        addUser(2345, "Teslim");
        addUser(3456, "Tommy");
        addUser(4567, "Ghost");

        displayUsers();

        toggleActiveStatus(3456);

        displayUsers();
    }
}

