package com.akash.runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.akash.entity.Account;
import com.akash.service.AccountService;

@Component
public class BankingApplication implements CommandLineRunner {

	@Autowired
	private AccountService service;

	@Override
	public void run(String... args) throws Exception {

//		try {
//
//			Account account = new Account();
//			
//			service.createAccount(account);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			
//		System.out.println(service.withdrawal(1000000l, 25000D));	
//			
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
		
//		try {
//			
//			System.out.println(service.showAccount(1000000l)); 
//			
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
		
		try {
			
		System.out.println(service.transferMoney(1000000l,1l, 20000D));	
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
