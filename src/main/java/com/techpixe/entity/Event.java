package com.techpixe.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "event")
@Data
public class Event
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    @Column(name = "event_name", nullable = false)
    private String eventName;

    @Column(name = "event_type", nullable = false)
    private String eventType;

    @Column(name = "event_date", nullable = false)
    private LocalDate eventDate;

    @Column(name = "event_time", nullable = false)
    private LocalTime eventTime;

    @Column(nullable = false)
    private String location;

    @Column(name = "host_name", nullable = false)
    private String hostName;

    @Column(name = "contact_email", nullable = false)
    private String contactEmail;

    @Column(name = "contact_number", nullable = false)
    private String contactNumber;

    private String description;

    @Column(name = "shareable_link")
    private String shareableLink;

 // 🆕 Added fields
    @Column(name = "expiry_date", nullable = false)
    private LocalDate expiryDate;

    @Column(name = "expiry_time", nullable = false)
    private LocalTime expiryTime;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_creator_id", nullable = false)
    @JsonBackReference
    private EventCreater eventCreator;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    private LocalDateTime updatedAt;
}