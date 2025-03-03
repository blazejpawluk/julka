package com.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.model.PackageValidity;

public interface PackageValidityRepository extends JpaRepository<PackageValidity, String> {
	public List<PackageValidity> findAll();	

	public Optional<PackageValidity> findByName(String name);
}