package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.model.ReportMasses;

public interface ReportMassesRepository extends JpaRepository<ReportMasses,Long> {
	
}