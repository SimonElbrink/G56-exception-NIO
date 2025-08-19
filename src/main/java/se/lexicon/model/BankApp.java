package se.lexicon.model;

import se.lexicon.exception.ExceptionHandler;
import se.lexicon.exception.InsufficientFundsException;

public class BankApp {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();
//
//
//        // ✅ First try-catch: Handling deposit errors
//        try {
//            account.deposit(100); // Depositing 100
//            account.deposit(-10); // Invalid deposit
//        } catch (IllegalArgumentException e) {
//            System.err.println("Deposit failed: " + e.getMessage());
//        }
//
//        // ✅ Second try-catch: Handling withdrawal errors separately
//        try{
//            account.withdraw(900);
//        } catch (InsufficientFundsException e) {
//            System.err.println("Transaction failed: " + e);
//        }
//
//
//
//        System.out.println("------------------------------");
//        /*
//        If all operations are logically related, using one try block makes sense.
//        Reduces redundant code.
//         */
//        try {
//            account.deposit(100); // Depositing 100
//            account.deposit(-10); // Invalid deposit
//
//            account.withdraw(900);
//        } catch (IllegalArgumentException e) {
//            System.err.println("Deposit failed: " + e.getMessage());
//        }catch (InsufficientFundsException e) {
//            System.err.println("Transaction failed: " + e);
//        }
//

        //Using an Exception Handler can be useful
        try {
            account.deposit(100); // Depositing 100
            account.deposit(-10); // Invalid deposit

            account.withdraw(900);
        } catch (Exception e) {
            ExceptionHandler.handleException(e);
        }

    }
}
