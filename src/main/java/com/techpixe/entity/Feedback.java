package com.techpixe.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Feedback 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long feedBackId;
	
	@Column(name="full_name", nullable = false)
	private String fullName;
	
	@Column(name="email", nullable = false)
	private String email;
	
	@Lob              // <-- allows long text storage
    @Column(columnDefinition = "TEXT", nullable = false)
	private String message;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="eventCreatorId", nullable = false)
	@JsonBackReference
	private EventCreater eventCreater;
}
