package com.lpu.credit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.credit.entity.Credit;
import com.lpu.credit.repository.CreditRepository;

@RestController
@RequestMapping("/credits")
public class CreditController {

	@Autowired
	private CreditRepository repo;
	
	@PostMapping("/credit")
	public Credit addingCredit(@RequestPart("credit") Credit credit) {
		return repo.save(credit);
	}
	
	@GetMapping("/getCredit/{id}")
	public Credit gettingCredit(@PathVariable int id) {
		return repo.findById(id).get();
	}
}
