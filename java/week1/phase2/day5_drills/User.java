

public class User {
   private int Id;
   private String name;
   private boolean activeStatus;

    public User(int Id, String name){
        this.Id = Id;
        this.name = name;
        this.activeStatus = true;
    }

    public int getUserId(){
        return this.Id;
    }

    public String getUserName(){
        return  this.name;
    }

    public boolean getUserStatus(){
        return this.activeStatus;
    }

    public void FlipStatus(){
        this.activeStatus = !this.activeStatus;
    }


}

