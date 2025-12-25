package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.Bank;
import com.repository.BankRepository;

@Repository
public class BankDao 
{
	@Autowired
	BankRepository br;
	
	public String postAll(List<Bank> bank) {
		// TODO Auto-generated method stub
		br.saveAll(bank);
		return "Saved successfully";
	}

	public List<Bank> getAll() {
		// TODO Auto-generated method stub
		return br.findAll();
	}

	public String deleteAll() {
		// TODO Auto-generated method stub
		br.deleteAll();
		return "All deleted successfully";
	}

	public String getBranchName(String ifsc) {
		// TODO Auto-generated method stub
		return br.getBranchName(ifsc);
	}

}
