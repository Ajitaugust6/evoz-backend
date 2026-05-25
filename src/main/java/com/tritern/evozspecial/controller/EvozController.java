package com.tritern.evozspecial.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tritern.evozspecial.document.EvozDocument;
import com.tritern.evozspecial.entity.EvozEntity;
import com.tritern.evozspecial.entity.FinalEntity;
import com.tritern.evozspecial.service.EvozService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping(value = "/evoz")
public class EvozController {

	private EvozService evozService;

	@Autowired
	public EvozController(EvozService evozService) {
		this.evozService = evozService;
	}

	// MapDatabase API
	@GetMapping("/getmapped")
	public FinalEntity getMapped(@RequestParam(value = "email") String email) {
		return evozService.mapEntity(email);
	}

	// Image API
	@GetMapping("/getimg/{email}")
	public EvozDocument getImg(@PathVariable(value = "email") String email) {
		return evozService.getFinalData(email);
	}

	// Create User API
	@PostMapping("/register")
	public String createEvozUser(@RequestBody EvozEntity evozEntity) {
		System.out.println("Create User API Hit: " + evozEntity.getEmail());
		return evozService.signUp(evozEntity);
	}

	// Login User API
	@GetMapping("/login")
	public String loginEvozUser(
			@RequestParam(value = "email") String email,
			@RequestParam(value = "password") String password) {
		return evozService.loginEvozMUser(email, password);
	}

	// List Users API (Fixed Pagination Bug)
	@GetMapping("/listusers")
	public List<EvozEntity> listAllUsers(@RequestParam(value = "pageNo", required = false) Integer pageNo) {
		// Frontend starts at 0, Service expects a 1-based index (it subtracts 1)
		int safePageNo = (pageNo != null && pageNo >= 0) ? pageNo + 1 : 1;
		return evozService.getList(safePageNo);
	}

	// Get Normal List Count
	@GetMapping("/listcount")
	public Integer getListCount() {
		return evozService.getCount();
	}

	// Filter List User API (Fixed Pagination Bug)
	@GetMapping("/search/listusers")
	public List<EvozEntity> searchListUser(
			@RequestParam(name = "keyword", required = false) String keyword,
			@RequestParam(value = "pageNo", required = false) Integer pageNo) {
		
		int safePageNo = (pageNo != null && pageNo >= 0) ? pageNo + 1 : 1;
		return evozService.getFilter(keyword, safePageNo);
	}

	// Get Filter List Count
	@GetMapping("/search/listcount")
	public Integer getFilterCount(@RequestParam(value = "keyword", required = false) String keyword) {
		return evozService.getSearchCount(keyword);
	}

	// Update User API
	@PutMapping("/update/{email}")
	public String updateEvozUsers(
			@PathVariable(value = "email") String email,
			@RequestParam(value = "emailid", required = false) String emailid,
			@RequestParam(value = "name", required = false) String name,
			@RequestParam(value = "username", required = false) String username) {
		return evozService.updateEvozUser(name, email, emailid, username);
	}

	// Delete User API
	@DeleteMapping("/delete/{email}")
	public String deleteEvozUser(@PathVariable(value = "email") String email) {
		System.out.println("Deleting user: " + email);
		return evozService.removeUser(email);
	}

	// Insert Image API
	@PostMapping("/addimage")
	public String addImg(@RequestBody EvozDocument photo) {
		return evozService.insertImage(photo);
	}
}