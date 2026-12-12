import java.util.ArrayList;
import java.util.Scanner;

public class AtmProject{
    static ArrayList<String[]> transactions = new ArrayList<>();
    static String pin = "0000";
    static double balance = 0;

    static boolean updateTransactionLogs (String type, double amount, double balanceAfter ){
        if(type != "withdraw" && type != "deposit"){
            System.out.println( "Invalid Transaction Type!");
            return false;
        }
        String [] entry = {type, String.valueOf(amount), String.valueOf(balanceAfter)};
        transactions.add(entry);
        System.out.println(type + " of " + Math.abs(amount) + " made succesfully.");
        return true;
    }


    static ArrayList<String[]> getStatementOfAccount(){
        if(transactions.size() == 0){
            System.out.println("\n You have no transactions.");
        }else{
        System.out.println("\t ==== TRANSACTIONS ======");
        System.out.printf("\n \t%10s %13s %13s\n", "TYPE", "AMOUNT", "BALANCE");
        System.out.println("---------------------------------------------------------------------------");
        for(String[] transaction:transactions){
            System.out.printf("\n\t%10s %13s %13s \n", transaction[0], transaction[1], transaction[2]);
        }
    }
        return transactions;
    }


    static ArrayList<String[]> getTransactionsBasedOnThresHoldAmount(double amount){
        ArrayList<String[]> newTransactions = new ArrayList<>();
        if(transactions.size() == 0){
            System.out.println("\n You have no transactions.");
        }else{
        for(String[] transaction: transactions){
            if (Math.abs(Double.parseDouble(transaction[1])) >= amount){
                newTransactions.add(transaction);
            }
        }
         System.out.println("\t ==== FILTERED TRANSACTIONS ======");
        System.out.printf("\n \t%10s %13s %13s\n", "TYPE", "AMOUNT", "BALANCE");
        System.out.println("---------------------------------------------------------------------------");
         for(String[] transaction: newTransactions){
            System.out.printf("\n\t%10s %13s %13s \n", transaction[0], transaction[1], transaction[2]);
        }
    }

        return newTransactions;
     
    }


    static boolean createUserPin(String pinValue){
        if (pinValue.equals("0000") ){
            System.out.println("You can not set pin to defaut value: \"0000\". Use another pin");
            return false;
        }else if(pinValue.length() < 4 || pinValue.length() > 4){
            System.out.println("Pin can only be 4 digits");
            return false;
        }else{
            pin = pinValue;
            return true;
        }
    }

    static String getUserPin(){
        return pin;
    }

    static boolean Deposit(double amount){
        if(amount == 0){
            System.out.println("Your deposit should be more than 0.");
            return false;
        }else if(amount < 0){
            System.out.println("Your deposit cannot be less than or equal to 0");
            return false;
        }else{
            balance+=amount;
            boolean res = updateTransactionLogs("deposit", amount, balance);
           return res;
        }
    }

    static double getBalance(){
        return balance;
    }

    static boolean Withdraw(double amount){
        if(amount <= 0 ){
            System.out.println("You can not withdraw less than or equal to 0");
            return false;
        }else if (amount > getBalance()){
            System.out.println("Insufficient Balance");
            return false;
        } else{
            balance-=amount;
            boolean response = updateTransactionLogs("withdraw", -amount, balance);
            return response;
        }
    }

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while(true){
            System.out.println("\n\t=====> Slick ATM Simulation Center <======\n");
            System.out.println("\t 1. Deposit\s 2. Withdraw\s 3. Get All Transactions.\s 4. Filter Transactions\s 5. Check Balance\s 0. Exit\n");
            System.out.print("Enter your choice: " );
            int choice = input.nextInt();
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                   double amnt = input.nextInt();
                    Deposit(amnt);
                    break;
                case 2:
                    System.out.print("Enter amount to Withdraw: ");
                    amnt = input.nextInt();
                    Withdraw(amnt);
                    break;
                case 3:
                    getStatementOfAccount();
                    break;
                case 4:
                    System.out.print("Enter amount to filter above: ");
                    amnt= input.nextInt();
                    getTransactionsBasedOnThresHoldAmount(amnt);
                    break;
                case 5:
                    System.out.println(getBalance());
                    break;
                case 0:
                    System.out.println("Closing ATM...");
                    return ;
                default:
                    System.out.println("Invalid option.");
                    break;
            }

        }
    }
}