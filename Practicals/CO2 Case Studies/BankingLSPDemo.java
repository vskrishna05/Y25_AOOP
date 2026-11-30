// Case Study 2: Online Banking System - Liskov Substitution Principle
import java.util.*;

public class BankingLSPDemo {
    interface BankAccount {
        void deposit(double amount);
        boolean withdraw(double amount);
        double balance();
    }

    static abstract class BaseAccount implements BankAccount {
        protected double funds;
        public void deposit(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            funds += amount;
        }
        public double balance() { return funds; }
    }

    static class SavingsAccount extends BaseAccount {
        public boolean withdraw(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            if (amount > funds) return false;
            funds -= amount; return true;
        }
    }

    static class CurrentAccount extends BaseAccount {
        private final double overdraftLimit;
        CurrentAccount(double overdraftLimit) { this.overdraftLimit = overdraftLimit; }
        public boolean withdraw(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            if (amount > funds + overdraftLimit) return false;
            funds -= amount; return true;
        }
    }

    static class FixedDepositAccount {
        private final double principal;
        FixedDepositAccount(double principal) {
            if (principal <= 0) throw new IllegalArgumentException("Principal must be positive");
            this.principal = principal;
        }
        double maturityValue(double rate) { return principal * (1 + rate); }
    }

    static void runCommonBankingFlow(BankAccount account) {
        account.deposit(500);
        boolean result = account.withdraw(100);
        System.out.printf("%s | withdrawal=%s | balance=%.2f%n",
                account.getClass().getSimpleName(), result, account.balance());
    }

    static void substitutabilityTest(BankAccount account) {
        double before = account.balance();
        account.deposit(100);
        boolean ok = account.balance() == before + 100;
        System.out.println(account.getClass().getSimpleName() + " deposit contract: " + (ok ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount();
        BankAccount current = new CurrentAccount(300);
        runCommonBankingFlow(savings);
        runCommonBankingFlow(current);
        substitutabilityTest(new SavingsAccount());
        substitutabilityTest(new CurrentAccount(300));
        FixedDepositAccount fd = new FixedDepositAccount(10000);
        System.out.printf("Fixed deposit maturity at 6%%: %.2f%n", fd.maturityValue(0.06));
        System.out.println("Design note: fixed deposit is not forced into the withdrawable BankAccount contract.");
    }
}
