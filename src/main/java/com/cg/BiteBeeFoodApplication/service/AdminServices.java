package com.cg.BiteBeeFoodApplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.BiteBeeFoodApplication.entity.Admin;
import com.cg.BiteBeeFoodApplication.repository.AdminRepository;

@Service
public class AdminServices {
	@Autowired
	AdminRepository repo;
	
	// 1.add Admin
	public void addAdmin (Admin admin) {
	repo.save(admin);
	}
	
	
	public void delete(int id) {
	repo.deleteById(id);
	}
	
	
	public List<Admin> getAll() {
	List<Admin> admins= repo.findAll();
	return admins;
	}
	
	
	public Admin getAdmin(int id) {
	Admin admin = repo.findById(id).get();
	return admin;
	}
	
	public void update(Admin admin,int id) {
		
		Admin admin1 =repo.findById(id).get();
		admin1.setAdminName(admin.getAdminName());
		admin1.setAdminEmail(admin.getAdminEmail());
		admin1.setAdminPassword(admin.getAdminPassword());
		repo.save(admin1);
	}
	public Admin findByAdminEmail(String email) {
		return repo.findByAdminEmail(email);
	}
	public boolean validateAdminCredentials(String email,String password) {
		Admin admin=repo.findByAdminEmail (email);
		if(admin!=null && admin.getAdminPassword().equals(password))
		{
		return true;
		}
		return false;
	}
	

}
