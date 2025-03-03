package com.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.model.Structure;

public interface StructureRepository extends JpaRepository<Structure, String> {
	public List<Structure> findAll();	

	public Optional<Structure> findByName(String name);
}