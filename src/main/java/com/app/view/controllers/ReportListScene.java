package com.app.view.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;

import com.app.service.ReportService;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

@Controller
public class ReportListScene {
	private ReportService reportService;

	@FXML
	private VBox content;

	public ReportListScene(ReportService reportService) {
		this.reportService = reportService;
	}

	@FXML
	public void initialize() {
		List<String> reportList = reportService.getReports();

		if (reportList.size() == 0) {
			content.getChildren().add(new Label("Brak Twoich raportów wykonanych dzisiaj."));
		} else {
			for (String report : reportList) {
				content.getChildren().add(new Label(report));
			}
		}

	}
}