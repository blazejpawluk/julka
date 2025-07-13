package com.app.service;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.App;
import com.app.model.Report;
import com.app.repository.ReportRepository;

@Service
public class ReportService {
	@Autowired
	private ReportRepository reportRepository;

	@Autowired
	private UserService userService;

	public Report saveReport(Report report) {
		return reportRepository.save(report);
	}

	public List<String> getProductNames() {
		return reportRepository.getProducts();
	}

	public List<Report> getReports() {
		return reportRepository.findByUserAndDate(userService.getUserName(App.userId), new Date(System.currentTimeMillis()));
	}
}