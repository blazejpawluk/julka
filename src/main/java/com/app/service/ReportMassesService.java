package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.Report;
import com.app.model.ReportMasses;
import com.app.repository.ReportMassesRepository;

@Service
public class ReportMassesService {
	@Autowired
	private ReportMassesRepository reportMassesRepository;
	
	public ReportMasses save(ReportMasses reportMasses) {
		return reportMassesRepository.save(reportMasses);
	}

	public List<ReportMasses> findByReport(Report report) {
		return reportMassesRepository.findByReport(report);
	}

	public long deleteByReport(Report report) {
		return reportMassesRepository.deleteByReport(report);
	}
}