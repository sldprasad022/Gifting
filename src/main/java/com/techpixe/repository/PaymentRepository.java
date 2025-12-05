package com.techpixe.repository;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.techpixe.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long>
{
	Page<Payment> findByEventEventId(Long eventId, Pageable pageable);
	
	@Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p " +
	           "WHERE p.event.eventId = :eventId AND p.eventCreatorId = :eventCreatorId AND p.status = 'SUCCESS'")
	    Long getTotalAmountByEventAndCreator(@Param("eventId") Long eventId,@Param("eventCreatorId") Long eventCreatorId);
	
	@Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p " +
	           "WHERE p.eventCreatorId = :eventCreatorId AND p.status = 'SUCCESS'")
	    Long getTotalAmountByEventCreator(@Param("eventCreatorId") Long eventCreatorId);
	
	@Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.status = 'SUCCESS'")
	BigDecimal getTotalSuccessAmount();

	                                         
}
