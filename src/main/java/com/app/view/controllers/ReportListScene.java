package com.app.view.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;

import com.app.App;
import com.app.model.Report;
import com.app.model.ReportMasses;
import com.app.service.ReportMassesService;
import com.app.service.ReportService;
import com.app.storage.MassesStorage;
import com.app.view.SceneManager;
import com.app.view.SceneType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

@Controller
public class ReportListScene {
	private ReportService reportService;
	private ReportMassesService reportMassesService;

	@FXML
	private VBox content;

	public ReportListScene(ReportService reportService, ReportMassesService reportMassesService) {
		this.reportService = reportService;
		this.reportMassesService = reportMassesService;
	}

	@FXML
	public void initialize() {
		List<Report> reportList = reportService.getReports();

		if (reportList.size() == 0) {
			content.getChildren().add(new Label("Brak Twoich raportów wykonanych dzisiaj."));
		} else {
			for (Report report : reportList) {
				Button reportButton = new Button(report.getProduct());
				reportButton.getStyleClass().add("report-button");
				reportButton.setPrefWidth(Double.MAX_VALUE);
				reportButton.setOnAction(event -> {
					App.report = report;
					List<ReportMasses> masses = reportMassesService.findByReport(report); 
					try {
						SceneManager.getInstance().setScene(SceneType.REPORT);
						for (int i = 0; i < 10; i++) {
							MassesStorage.values[i] = masses.get(i).getValue();
						}
					} catch (Exception e) {}
				});
				content.getChildren().add(reportButton);
			}
		}

	}
}