package com.tritern.evozspecial.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.tritern.evozspecial.component.PasswordSalt;
import com.tritern.evozspecial.document.EvozDocument;
import com.tritern.evozspecial.entity.EvozEntity;
import com.tritern.evozspecial.entity.FinalEntity;
import com.tritern.evozspecial.repository.EvozRepo;
import com.tritern.evozspecial.repository.EvozRepository;

@Service
public class EvozService {

	private EvozRepo evozRepo;

	private EvozRepository evozRepository;

	private PasswordSalt passwordSalt;

	@Autowired
	public EvozService(EvozRepo evozRepo, EvozRepository evozRepository, PasswordSalt passwordSalt) {
		this.evozRepo = evozRepo;
		this.evozRepository = evozRepository;
		this.passwordSalt = passwordSalt;
	}

	// Database Connections
	public FinalEntity mapEntity(String email) {
		EvozEntity evozEntity = evozRepository.findByEmail(email);
		EvozDocument evozDocument = evozRepo.findByEmail(email);
		FinalEntity allData = new FinalEntity();
		
		if (evozEntity != null) {
			allData.setEmail(email);
			allData.setName(evozEntity.getName());
			allData.setUsername(evozEntity.getUsername());
			if (evozDocument != null) {
				allData.setPhoto(evozDocument.getPhoto());
			}
			return allData;
		} else {
			return null;
		}
	}

	// Create User
	public String signUp(EvozEntity evozEntity) {
		if (evozEntity != null) {
			if (evozRepository.existsByEmail(evozEntity.getEmail())) {
				return "This User already exists";
			} else {
				String salt = passwordSalt.getSalt(30);
				String securePass = passwordSalt.generateSecurePassword(evozEntity.getPassword(), salt);
				evozEntity.setPassword(securePass);
				evozEntity.setSalt(salt);
				evozRepository.save(evozEntity);

				return "User Added Successfully";
			}
		} else {
			return "No data found";
		}
	}

	// Login User
	public String loginEvozMUser(String email, String password) {
		EvozEntity evozEntity = evozRepository.findByEmail(email);
		if (evozEntity != null) {
			String salt = evozEntity.getSalt();
			String securePass = passwordSalt.generateSecurePassword(password, salt);
			if (evozEntity.getPassword().equals(securePass)) {
				return "Login Successfully";
			} else {
				return "Password is Incorrect";
			}
		} else {
			return "User is invalid";
		}
	}

	// List All Users
	public List<EvozEntity> getList(Integer pageNo) {
		Pageable paging = PageRequest.of(pageNo - 1, 9);
		Page<EvozEntity> pagedResult = evozRepository.findAll(paging);
		return pagedResult.getContent();
	}

	// Get Normal List Count
	public int getCount() {
		return (int) evozRepository.count();
	}

	// List Filtered Users (FIXED: Type Mismatch)
	public List<EvozEntity> getFilter(String keyword, Integer pageNo) {
		Pageable paging = PageRequest.of(pageNo - 1, 9);
		
		if (keyword != null && !keyword.trim().isEmpty()) {
			Page<EvozEntity> searchPage = evozRepository.searchUsers(keyword, paging);
			return searchPage.getContent(); // Extracts the List from the Page
		} else {
			return null;
		}
	}

	// Get Search List Count (FIXED: Performance Issue)
	public Integer getSearchCount(String keyword) {
		// This now calls an optimized COUNT query rather than fetching all data into memory
		return evozRepository.countSearchUsers(keyword);
	}

	// Update User
	public String updateEvozUser(String name, String email, String emailid, String username) {
		if (email != null) {
			EvozEntity userUp = evozRepository.findByEmail(email);

			userUp.setEmail(emailid);
			userUp.setUsername(username);
			
			// Only update name if it has actually changed
			if (!userUp.getName().equals(name)) {
				userUp.setName(name);
			}
			
			evozRepository.save(userUp);
			return "Updated the User";
		} else {
			return "null error";
		}
	}

	// Delete User
	public String removeUser(String email) {
		EvozEntity evozEntity = evozRepository.findByEmail(email);
		if (evozEntity != null) {
			evozRepository.delete(evozEntity);
			return "user deleted";
		} else {
			return "user doesn't exist";
		}
	}

	// Insert Image
	public String insertImage(EvozDocument emailData) {
		EvozDocument evozDocument = evozRepo.findByEmail(emailData.getEmail());
		EvozEntity evozEntity = evozRepository.findByEmail(emailData.getEmail());
		
		if (evozDocument == null) {
			EvozDocument newDocument = new EvozDocument();
			newDocument.setEmail(evozEntity.getEmail());
			newDocument.setPhoto(emailData.getPhoto());
			evozRepo.save(newDocument);
			return "Photo Added";
		} else if (evozDocument.getEmail().equals(emailData.getEmail())) {
			List<String> images = evozDocument.getPhoto();
			
			if (images == null) {
				images = new ArrayList<>();
			}
			images.addAll(emailData.getPhoto());
			evozDocument.setPhoto(images);
			evozRepo.save(evozDocument);
			
			return "Photo added into the list";
		} else {
			return "Try again later";
		}
	}

	// Get Image Data
	public EvozDocument getFinalData(String email) {
		return evozRepo.findByEmail(email);
	}
}