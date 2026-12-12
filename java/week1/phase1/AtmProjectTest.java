import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class AtmProjectTest {
    @BeforeEach 
    void setUp(){
        AtmProject.balance = 0;
        AtmProject.transactions.clear();
        AtmProject.pin = "0000";
    }

    @Test 
    void testCreateUserPin(){
        boolean result = AtmProject.createUserPin("0000");
        assertFalse(result);
        result = AtmProject.createUserPin("123");
        assertFalse(result);
         result = AtmProject.createUserPin("1234");
        assertTrue(result);
    }

    @Test void testGetUserPin(){
         AtmProject.createUserPin("1234");
        String result = AtmProject.getUserPin();
        assertEquals("1234", result);
         result = AtmProject.getUserPin();
        assertNotEquals("0000", result);
    }

    @Test void testDeposit(){
        boolean response = AtmProject.Deposit(2000);
        assertTrue(response);
        double actualBal = AtmProject.getBalance();
        assertEquals(2000, actualBal);
        response = AtmProject.Deposit(0);
        assertFalse(response);
        actualBal = AtmProject.getBalance();
        assertEquals(2000, actualBal);
        response = AtmProject.Deposit(-100);
        assertFalse(response);
        actualBal = AtmProject.getBalance();
        assertEquals(2000, actualBal);
        response = AtmProject.Deposit(450.20);
        assertTrue(response);
        actualBal = AtmProject.getBalance();
        assertEquals(2450.20, actualBal);
    }

    @Test void testWithdraw(){
        AtmProject.Deposit(2000);
        boolean response = AtmProject.Withdraw(60000000);
        assertFalse(response);
        response = AtmProject.Withdraw(0);
        assertFalse(response);
        response = AtmProject.Withdraw(-10);
        assertFalse(response);
        response = AtmProject.Withdraw(250);
        assertTrue(response);
        double Bal = AtmProject.getBalance();
        assertEquals(1750.00, Bal);
    }

    @Test void testStatementCheck(){
      
         AtmProject.Deposit(2000);
         AtmProject.Deposit(500000);
         AtmProject.Deposit(50);
         AtmProject.Deposit(1000);
         AtmProject.Deposit(1500);
         AtmProject.Withdraw(60);
         AtmProject.Withdraw(70000000);
         AtmProject.Withdraw(5000);
         AtmProject.Withdraw(500);
         
         String [][] entry= {
              {"deposit", "2000", "2000"},
              {"deposit", "500000", "502000"},
              {"withdraw", "-5000", "499490"}
         };
         ArrayList<String[]> transactions = AtmProject.getStatementOfAccount();

         for (String[] singleEntry: entry){
           for(String[] transaction : transactions){
            assertNotEquals(singleEntry, transaction);
           }
        }

         String [][] currentEntry= {
              {"deposit", "2000.0", "2000.0"},
              {"deposit", "500000.0", "502000.0"},
              {"deposit", "50.0", "502050.0"},
              {"deposit", "1000.0", "503050.0"},
              {"deposit", "1500.0", "504550.0"},
              {"withdraw", "-60.0", "504490.0"},
              {"withdraw", "-5000.0", "499490.0"},
              {"withdraw", "-500.0", "498990.0"},
         };

         int index = 0;
         for (String[] SinglecurrentEntry: currentEntry){
            int index2 =0;
            for (String[] transaction: transactions){
                if (index == index2){
                assertArrayEquals(SinglecurrentEntry, transaction);
                }index2++;
            }
            index++;
         }
    }

    @Test void testGetTransactionBasedOnThresHoldAmount(){
         AtmProject.Deposit(2000);
         AtmProject.Deposit(500000);
         AtmProject.Deposit(50);
         AtmProject.Deposit(1000);
         AtmProject.Deposit(1500);
         AtmProject.Withdraw(60);
         AtmProject.Withdraw(70000000);
         AtmProject.Withdraw(5000);
         AtmProject.Withdraw(500);
         
         String [][] entry= {
              {"deposit", "2000.0", "2000.0"},
              {"deposit", "500000.0", "502000.0"},
              {"withdraw", "-5000.0", "499490.0"}
         };

         ArrayList<String[]> transactions = AtmProject.getTransactionsBasedOnThresHoldAmount(2000);
            for(int index = 0; index < entry.length; index++){
                int index2 = 0;
                for (String[] transaction: transactions){
                    if (index == index2){
                        assertArrayEquals(entry[index], transaction);
                    }
                    index2++;
                }
            }
    }
}
