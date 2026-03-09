package workshop.account.control;

import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
	public static void main(String[] args) {
		//Account 객체생성
		Account account = new Account();
		//고객번호 : “A1100”, 계좌번호 : “221-22-3477”, 잔액 : 100000
		account.setCustId("A1100");
		account.setAccId("221-22-3477");
		account.deposit(100000);
		
		System.out.println("고객번호 : " + account.getCustId());
		System.out.println("계좌번호 : " + account.getAccId());
		System.out.println("잔액 : " + account.getBalance());
		
		try {
			//오버로딩된 생성자를 호출
			Account account2 = new Account("A1200", "321-22-3477");
			account2.deposit(15000);
			account2.withdraw(10000);
			
			//Account의 부모 클래스인 object 클래스의 toString 메서드가 호출된거임
			System.out.println(account2.toString());
			
			account2.withdraw(10000);
		}catch(InsufficientBalanceException e) {
			System.out.println(e.getMessage() + e.getCurrentBalance());
		}
	}
}
