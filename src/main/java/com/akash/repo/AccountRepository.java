package com.akash.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akash.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{

}
