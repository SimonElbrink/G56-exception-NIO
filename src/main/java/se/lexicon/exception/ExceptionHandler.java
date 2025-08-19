package se.lexicon.exception;

public class ExceptionHandler {

    public static void handleException(Exception exception) {

        switch (exception) {
            case IllegalArgumentException ex -> System.out.println("Deposit failed: " + ex.getMessage());

            case InsufficientFundsException ex ->
                    System.err.println("Transaction failed due to insufficient funds: " + ex.getMessage());

            case SecurityException ex -> System.out.println("Security error: Access denied!");

            default -> {
                System.out.println("Unexpected error occurred: " + exception.getClass().getSimpleName());
                exception.printStackTrace(); // Print stack trace for debugging
            }
        }


    }
}
