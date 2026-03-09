package workshop.account.entity;

import workshop.account.exception.InsufficientBalanceException;

public class Account {
	private String custId;
	private String accId;
	private int balance;
	
	public Account() {
		System.out.println(this.getClass().getName() + "기본호출자 생성됨");
	}
	
	//Constructor 오버라이딩
	public Account(String custId, String accId) {
		setCustId(custId);
		this.accId = accId;
	}
	//값을 변경하는 setter method
//	private void setBalance(int balnace) {
//		this.balance=balance;
//	}
	public void setAccId(String accId) {
		this.accId = accId;
	}
	public void setCustId(String custId) {
		this.custId = custId;
	}
	//값을 받아가는 getter method
	public String getCustId() {
		return custId;
	}
	public String getAccId() {
		return accId;
	}
	public int getBalance() {
		return balance;
	}
	//입금
	public void deposit(int amount) {
		//this.balance = this.balance + amount
		this.balance += amount;
	}
	//출금
	public void withdraw(int amount) throws InsufficientBalanceException {
		if(amount>balance) {
			throw new InsufficientBalanceException("잔액이 부족합니다. 현재잔액은 ", balance);
		}
		this.balance -= amount;
	}
	//메서드 제정의
	@Override
	public String toString() {
		return "Account [고객번호" + custId + ", 계좌번호" + accId + ", 잔액" + balance + "]";
	}
}
