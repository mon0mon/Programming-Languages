package jdk_21;

/**
 * @link <a href="https://www.inflearn.com/course/%EC%9D%B8%ED%94%84%EB%9F%B0-%ED%87%B4%EA%B7%BC%EA%B8%B8-%EB%B0%8B%EC%97%85-springboot-joshlong">Josh Long Spring Boot Meetup</a>
 */

//  JDK 21 FEATURES
//  Support DATA ORIENTED PROGRAMMING
//  - sealed types
//  - records
//  - pattern matching
//  - smart switch expressions

//  Sealed types
sealed interface Loan permits SecureLoad, UnsecureLoan {}

final class SecureLoad implements Loan {}

//  Using Records as a Data Carrier
record UnsecureLoan(float interest) implements Loan {}

class Loans {
    /**
     * JDK 21 example
     */
    String displayMessageFor(Loan loan) {
        //  Smart switch expressions with Sealed types
        //  which means that the compiler will check if all the cases are covered
        return switch (loan) {
            case UnsecureLoan(var interest) -> "ouch! that " + interest + "% rate hurts.";
            case SecureLoad secureLoad -> "good job. well done. you got a loan.";
        };
    }
}

class Loans_Old {
    /**
     * Before JDK 21 example
     */
    String displayMessageFor(Loan loan) {
        var msg = "";


        if (loan instanceof SecureLoad) {
            msg = "good job. well done. you got a loan.";
        }

        //  Compiler doesn't grantee that all loan types are covered
//        if (loan instanceof UnsecureLoan) {
//            var unsecureLoan = (UnsecureLoan) loan;
//            msg = "ouch! that " + unsecureLoan.interest() + "% rate hurts.";
//        }

        return msg;
    }
}

