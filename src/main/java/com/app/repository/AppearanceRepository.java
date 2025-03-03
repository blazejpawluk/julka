package com.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.model.Appearance;

public interface AppearanceRepository extends JpaRepository<Appearance, String> {
	public List<Appearance> findAll();	

	public Optional<Appearance> findByName(String name);
}