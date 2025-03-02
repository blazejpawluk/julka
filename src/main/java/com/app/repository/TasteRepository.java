package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.model.Taste;

public interface TasteRepository extends JpaRepository<Taste, String> {
	public List<Taste> findAll();	
}