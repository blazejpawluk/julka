package com.app.repository;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.app.model.Report;

public interface ReportRepository extends JpaRepository<Report, Long> {
	@Query("SELECT r.product FROM Report r GROUP BY r.product")
	public List<String> getProducts();

	@Query("SELECT product FROM Report WHERE user=:user AND date=:date")
	public List<String> getReports(@Param("user") String user, @Param("date") Date date);
}