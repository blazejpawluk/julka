package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Report;
import com.app.repository.ReportRepository;

@Service
public class ReportService {
	@Autowired
	private ReportRepository reportRepository;

	public Report saveReport(Report report) {
		return reportRepository.save(report);
	}

	public List<String> getProductNames() {
		return reportRepository.getProducts();
	}
}