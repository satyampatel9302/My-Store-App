package com.store.service;

import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.store.entities.Admin;
import com.store.entityRoles.Role;
import com.store.repository.AdminRepository;

@Service
public class AdminService {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Admin registerAdmin(Admin admin, boolean master) {
        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        admin.setRole(master ? Role.MASTER : Role.NORMAL);
        return adminRepository.save(admin);
    }

    public Admin findByUsername(String username) {
        return adminRepository.findByUsername(username).orElse(null);
    }
    
    public Admin findById(Long id) {
    	return adminRepository.findById(id).orElse(null);
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }
    

    public long countByRole(Role role) {
        return adminRepository.countByRole(role);
    }

    public void updateRole(Long id, Role role) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
        admin.setRole(role);
        adminRepository.save(admin);
    }
}
