package com.jsp.bankapplication.entity;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
@Entity
public class Account implements Serializable{
	@Id
	private long accountNumber;
	private String ifscCode;
	private String bankName;
	private String accountType;
	private double balance;
	private int pin;
	
	
//    @JoinColumn(name = "customer_id") // Foreign Key
	@OneToOne
    private Customer customer;
	public Account() {
		
	}

	public Account(long accountNumber, String ifscCode, String bankName, String accountType, double balance, int pin) {
		super();
		this.accountNumber = accountNumber;
		this.ifscCode = ifscCode;
		this.bankName = bankName;
		this.accountType = accountType;
		this.balance = balance;
		this.pin = pin;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}
	
	public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    @Override
    public String toString() {
        return "Account [accountNumber=" + accountNumber + ", ifscCode=" + ifscCode +
               ", bankName=" + bankName + ", accountType=" + accountType +
               ", balance=" + balance + ", pin=" + pin + "]";
    }
}
	
	
