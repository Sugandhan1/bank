package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entity.Bank;
import com.service.BankService;

@RestController
@RequestMapping("/bank")
public class BankController 
{
	@Autowired
	BankService bs;
	
	@PostMapping("/postall")
	public String postAll(@RequestBody List<Bank> bank)
	{
		return bs.postAll(bank);
	}
	
	@GetMapping("/getall")
	public List<Bank> getAll()
	{
		return bs.getAll();
	}
	
	@DeleteMapping("/deleteall")
	public String deleteAll()
	{
		return bs.deleteAll();
	}
	
	@GetMapping("/getbranchname/{ifsc}")
	public String getBranchName(@PathVariable String ifsc)
	{
		return bs.getBranchName(ifsc);
	}
}
