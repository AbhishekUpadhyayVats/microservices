package com.lpu.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties.Apiversion.Use;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.user.entity.User;
import com.lpu.user.repository.UserRepository;

@RequestMapping("/users")
@RestController
public class UserController {
	
	@Autowired
	private UserRepository repo;
	
	@PostMapping("/register")
	public User addingUser(@RequestBody User user) {
		return repo.save(user);
	}
	
	@GetMapping("/getUser/{id}")
	public User gettingUser(@PathVariable int id) {
		return repo.findById(id).get();
	}
}
