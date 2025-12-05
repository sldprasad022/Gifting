package com.techpixe.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.techpixe.entity.WalletAmountWithdrawlRequest;
import com.techpixe.enums.WithdrawlRequestStatus;

public interface WalletAmountWithdrawlRequestRepository extends JpaRepository<WalletAmountWithdrawlRequest, Long>
{
	Page<WalletAmountWithdrawlRequest> findAll(Pageable pageable);
	
	// Fetch requests by status with pagination
    Page<WalletAmountWithdrawlRequest> findByWithdrawlRequestStatus(WithdrawlRequestStatus status, Pageable pageable);
    
    Page<WalletAmountWithdrawlRequest> findByWithdrawlRequestStatusIn(List<WithdrawlRequestStatus> statuses,Pageable pageable );
            
            
     @Query("SELECT COALESCE(SUM(w.amount), 0) FROM WalletAmountWithdrawlRequest w " + "WHERE w.eventCreater.eventCreatorId = :eventCreatorId " + "AND w.withdrawlRequestStatus IN (:statuses)")      
     BigDecimal getTotalPendingAndHalfSuccessAmount(@Param("eventCreatorId") Long eventCreatorId,@Param("statuses") List<WithdrawlRequestStatus> statuses);
             
             

            
}
