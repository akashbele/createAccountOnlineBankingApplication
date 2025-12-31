package com.akash.service;

import com.akash.entity.Account;

public interface AccountService {
	
	public String createAccount(Account account);
	
	public String deposit(Long accountId, Double amount);
	
	public String withdrawal(Long accountId, Double amount);
	
	public Account showAccount(Long accountId);
	
	public String transferMoney(Long firstAccountId,Long secondAccountId,Double amount);
	

}
