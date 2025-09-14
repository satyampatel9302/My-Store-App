package com.store.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.entities.Admin;
import com.store.entityRoles.Role;

public interface AdminRepository extends JpaRepository<Admin, Long> {
	
	Optional <Admin> findByUsername(String username);
	
	List<Admin> findByEmail(String email);
	
	 long countByRole(Role role);
 
}
