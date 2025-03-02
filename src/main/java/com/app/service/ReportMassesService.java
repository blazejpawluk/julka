package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.model.ReportMasses;
import com.app.repository.ReportMassesRepository;

@Service
public class ReportMassesService {
	@Autowired
	private ReportMassesRepository reportMassesRepository;
	
	public ReportMasses save(ReportMasses reportMasses) {
		return reportMassesRepository.save(reportMasses);
	}
}