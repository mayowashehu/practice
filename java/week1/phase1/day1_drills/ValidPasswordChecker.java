import java.util.Scanner;

public class ValidPasswordChecker {
    static Scanner input = new Scanner(System.in);

    public static boolean isValidPassword(){
        boolean result = false;
        System.out.print("Enter password: ");
        String pass = input.nextLine();
        if(pass.length() < 8){
            System.out.println("Password length must be minumum of 8 and above..");
             return result= false;
        }else{
            result = true;
        }

        for (int index = 0; index < pass.length(); index ++){
            char ch = pass.charAt(index);
            if (ch >='0' && ch <= '9'){
                result=true;
                break;
            }else{
                if(index+1 == pass.length()){
                System.out.println("Password must contain atleast one digit! ");
                System.out.println(ch);
                return result = false;
                } 
            }
        }

         for (int index = 0; index < pass.length(); index ++){
            char ch = pass.charAt(index);
            if(ch >= 'A' && ch <= 'Z'){
                result = true;
                break;
            }else{
                 if(index+1 == pass.length()){
                System.out.println("Password must contain atleast one Uppercase! ");
                System.out.println(ch);
               return result = false;
                 }
            }
        }
         for (int index = 0; index < pass.length(); index ++){
            char ch = pass.charAt(index);
            if(ch >= 'a' && ch <= 'z'){
                result = true;
                break;
            }else{
                 if(index+1 == pass.length()){
                System.out.println("Password must contain atleast one Lowercase! ");
                System.out.println(ch);
                return result = false;
                 }
            }
        }

        return  result;
    }
    public static void main(String[] args){
       boolean response= isValidPassword();
       if(response == true){
        System.out.println("Password is Valid!");
       }else{
        System.out.println("Password is InValid!");
       }
    }
}
