package se.lexicon.exception;


//Decision Criteria for Checked vs(versus) Unchecked Exceptions
// 1. Checked Exceptions:
//    - Use when the caller is expected to handle the exception.
//    - Use when the exception is a result of an external condition (e.g., file not found, network error, database error).
//      - Missing configuration files
//      - Invalid data format in external files
//      - Connection timeouts

// 2. Unchecked Exceptions:
//    - Use when the exception is not expected to be handled by the caller.
//    - Use when the exception is a result of a programming error (e.g., null pointer, array index out of bounds).
//    - Use when the exception is a result of a logical error in the program.


public class InsufficientFundsException extends Exception {


    private final double currentBalance;
    private final double withdrawalAmount;

    public InsufficientFundsException(String message, double currentBalance, double withdrawalAmount) {
        super(message);
        this.currentBalance = currentBalance;
        this.withdrawalAmount = withdrawalAmount;
    }

    @Override
    public String toString() {
        return "InsufficientFundsException{" +
                "currentBalance=" + currentBalance +
                ", withdrawalAmount=" + withdrawalAmount +
                '}';
    }
}
