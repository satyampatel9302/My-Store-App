package com.store.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.entities.UserApp;

public interface UserAppRepository extends JpaRepository<UserApp, Long> {
	
	Optional<UserApp> findByName(String name);

	
	Optional<UserApp> findByEmail(String email);
	
	List<UserApp> findAllByEmail(String email);


}
