package com.techpixe.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techpixe.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long>
{
	Optional<Admin> findByEmail(String email);
}
