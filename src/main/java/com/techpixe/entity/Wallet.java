package com.techpixe.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Wallet 
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long walletId;

    private BigDecimal eventCreatorWalletBalanceAmount = BigDecimal.ZERO;   // default amount

    @OneToOne
    @JoinColumn(name = "event_creator_id", referencedColumnName = "eventCreatorId", unique = true)
    private EventCreater eventCreator;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;
    
    
}
