package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.entity.Bank;

public interface BankRepository extends JpaRepository<Bank,Integer>
{

	@Query("SELECT b.branchName FROM Bank b WHERE b.ifscCode = ?1")
	String getBranchName(String ifsc);

}
