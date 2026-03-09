package mylab.bank.control;

import mylab.bank.entity.*;

public class BankDemo {

    public static void main(String[] args) {

        Bank bank = new Bank();

        try {

            System.out.println("=== 계좌 생성 ===");

            SavingsAccount a1 = bank.createSavingsAccount("홍길동", 10000, 3.0);
            CheckingAccount a2 = bank.createCheckingAccount("김철수", 20000, 5000);
            SavingsAccount a3 = bank.createSavingsAccount("이영희", 30000, 2.0);

            bank.displayAllAccounts();

            System.out.println("\n=== 입금/출금 테스트 ===");

            a1.deposit(5000);
            a2.withdraw(3000);

            System.out.println("\n=== 이자 적용 테스트 ===");

            a1.applyInterest();

            System.out.println("\n=== 계좌 이체 테스트 ===");

            bank.transfer(a3.getAccountNumber(), a2.getAccountNumber(), 5000);

            bank.displayAllAccounts();

            a2.withdraw(7000);

        } catch (Exception e) {

            System.out.println("예외 발생: " + e.getMessage());

        }
    }
}