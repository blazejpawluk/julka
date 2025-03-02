package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.model.Smell;

public interface SmellRepository extends JpaRepository<Smell, String> {
	public List<Smell> findAll();	
}