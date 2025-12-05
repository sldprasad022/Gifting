package com.techpixe.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techpixe.entity.EventCreater;
import com.techpixe.entity.Wallet;

public interface WalletRepository extends JpaRepository<Wallet, Long> 
{
    boolean existsByEventCreator(EventCreater eventCreator);
    
    Wallet findByEventCreator(EventCreater eventCreator);
    
    Wallet findByEventCreatorEventCreatorId(Long eventCreatorId);

}
