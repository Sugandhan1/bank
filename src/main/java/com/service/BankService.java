package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.BankDao;
import com.entity.Bank;

@Service
public class BankService 
{
	@Autowired
	BankDao bd;

	public String postAll(List<Bank> bank) {
		// TODO Auto-generated method stub
		return bd.postAll(bank);
	}

	public List<Bank> getAll() {
		// TODO Auto-generated method stub
		return bd.getAll();
	}

	public String deleteAll() {
		// TODO Auto-generated method stub
		return bd.deleteAll();
	}

	public String getBranchName(String ifsc) {
		// TODO Auto-generated method stub 
		return bd.getBranchName(ifsc);
	}

	
}
