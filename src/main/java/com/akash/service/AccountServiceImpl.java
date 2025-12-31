package com.akash.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.akash.entity.Account;
import com.akash.repo.AccountRepository;

import jakarta.transaction.Transactional;

@Service
public class AccountServiceImpl implements AccountService {

	@Autowired
	private AccountRepository repository;

	@Override
	public String createAccount(Account account) {

		return "Account has been Created : " + repository.save(account).getAccountId();

	}

	@Override
	public String deposit(Long accountId, Double amount) {
		Account account = repository.findById(accountId).orElseThrow(() -> new RuntimeException("Invalid accountId"));

		account.setBalance(account.getBalance() + amount);

		repository.save(account);

		return amount + " Has Been Deposit on your Account : " + accountId;
	}

	@Override
	public String withdrawal(Long accountId, Double amount) {
		Account account = repository.findById(accountId).orElseThrow(() -> new RuntimeException("Invalid accountId"));

		account.setBalance(account.getBalance() - amount);

		repository.save(account);

		return amount + " Has Been withdrawal on your Account : " + accountId;
	}

	@Override
	public Account showAccount(Long accountId) {
		Account account = repository.findById(accountId).orElseThrow(() -> new RuntimeException("Invalid accountId"));

		return account;
	} 

	@Override
	@Transactional
	public String transferMoney(Long firstAccountId, Long secondAccountId, Double amount) {

		withdrawal(secondAccountId, amount);
		deposit(firstAccountId, amount);
		

		return amount + " Has been transfered from " + firstAccountId + " to " + secondAccountId;
	}

}
