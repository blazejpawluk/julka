package com.app.repository;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.model.Report;

public interface ReportRepository extends JpaRepository<Report, Long> {
	@Query("SELECT r.product FROM Report r GROUP BY r.product")
	public List<String> getProducts();

	public List<Report> findByUserAndDate(String user, Date date);
}