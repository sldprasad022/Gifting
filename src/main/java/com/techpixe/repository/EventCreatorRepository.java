package com.techpixe.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.techpixe.entity.EventCreater;
import com.techpixe.enums.Role;

public interface EventCreatorRepository extends JpaRepository<EventCreater, Long>
{
	//Optional<EventCreater> findByEmail(String email);
	
	Optional<EventCreater> findByMobileNumber(String mobileNumber);
	
	Page<EventCreater> findAll(Pageable pageable);
	
	Page<EventCreater> findByIsActiveEventCreatorStatus(boolean isActiveEventCreatorStatus, Pageable pageable);
	
	long countByRole(Role role);
	
	long countByRoleAndIsActiveEventCreatorStatusTrue(Role role);
	
	long countByRoleAndIsActiveEventCreatorStatusFalse(Role role);
}



