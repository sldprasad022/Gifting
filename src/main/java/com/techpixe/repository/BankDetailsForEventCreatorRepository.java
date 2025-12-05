package com.techpixe.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.techpixe.entity.BankDetailsForEventCreator;

public interface BankDetailsForEventCreatorRepository extends JpaRepository<BankDetailsForEventCreator, Long>
{
	Optional<BankDetailsForEventCreator> findByEventCreaterEventCreatorId(Long eventCreatorId);
	
	//BankDetailsForEventCreator findByEventCreater_EventCreatorId(Long eventCreatorId);
	
	@Query("SELECT b.isBankAccountVerify FROM BankDetailsForEventCreator b WHERE b.eventCreater.eventCreatorId = :eventCreatorId")
	Boolean isBankAccountVerified(Long eventCreatorId);

}
