package com.jsp.bankapplication.main;

import java.time.LocalDate;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.jsp.bankapplication.entity.Account;
import com.jsp.bankapplication.entity.Customer;
import com.jsp.bankapplication.util.JPAUtil;

public class BankApplication {
	public static void main(String[] args) {
		Customer c=new Customer(1047474L, "Rajat Singh",9469445288L,"rajat.singh@gmail.com",LocalDate.of(2000, 6, 11));
		Account a=new Account(123456788056L,
			    "ICICI0001234",
			    "ICICI Bank",
			    "Current",
			    55000.50,
			    122001);
				createAccount(c,a);
	}
	
	public static void createAccount(Customer customer,Account account){
		EntityManager em=JPAUtil.getEntityManagerFactory().createEntityManager();
		EntityTransaction et =em.getTransaction();
		
		try {
			et.begin();
			em.persist(customer);
			account.setCustomer(customer);
			em.persist(account);
			et.commit();
			System.out.println("Account Created Successfully.");
		}catch(Exception ex) {
			System.out.println(ex.getMessage());
		}finally {
			em.close();
		}
		
	}
}
