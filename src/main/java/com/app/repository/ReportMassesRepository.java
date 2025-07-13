package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.model.Report;
import com.app.model.ReportMasses;

import jakarta.transaction.Transactional;

public interface ReportMassesRepository extends JpaRepository<ReportMasses,Long> {
	public List<ReportMasses> findByReport(Report report);

	@Transactional
	public long deleteByReport(Report report);
}