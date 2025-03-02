package com.app.view.controllers;

import java.io.File;
import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Controller;

import com.app.service.GeneralService;
import com.app.service.ProductService;
import com.app.summary.FileGenerator;
import com.app.summary.ReportDTO;
import com.app.view.components.PopUp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;

@Controller
public class SummaryScene {
	private ProductService productService;
	private GeneralService generalService;

	@FXML
	private DatePicker startingDatePicker;

	@FXML
	private DatePicker endingDatePicker;

	@FXML
	private ComboBox<String> productComboBox;

	public SummaryScene(ProductService productService, GeneralService generalService) {
		this.productService = productService;
		this.generalService = generalService;
	}

	@FXML
	public void initialize() {
		ObservableList<String> productValues = FXCollections.observableArrayList(productService.findAllNames());
		productComboBox.setItems(productValues);
		productComboBox.setEditable(true);
		productComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(productComboBox.getItems().size() == productValues.size()) {
				productComboBox.setItems(productValues);
				productComboBox.hide();
			}
		});
		productComboBox.getEditor().setOnKeyTyped(keyEvent -> {
			filterList(productComboBox, productValues);
		});
	}

	@FXML
	public void handleGenerate() {
		FileChooser fileChooser = new FileChooser();
		fileChooser.setTitle("Zapisz jako");
		fileChooser.getExtensionFilters().add(new ExtensionFilter("pliki .xlsx", "*.xlsx"));

		File file = fileChooser.showSaveDialog(null);
		if(file != null) {
			try {
				List<ReportDTO> list = generalService.showReports(
					startingDatePicker.getValue() == null ? null : Date.valueOf(startingDatePicker.getValue()), 
					endingDatePicker.getValue() == null ? null : Date.valueOf(endingDatePicker.getValue()), 
					productComboBox.getValue() == "" ? null : productComboBox.getValue()
				);
				FileGenerator.summary(list, file);
				new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano podsumowanie", "Zapisano podsumowanie w pliku " + file.getName());
			} catch(Exception e) {System.out.println(e);}
		}
	}

	private void filterList(ComboBox<String> comboBox, ObservableList<String> list) {
		TextField editor = comboBox.getEditor();
		String writtenValue = editor.getText();

		if(writtenValue != null) {
			ObservableList<String> filteredList = FXCollections.observableArrayList();
			for(String value : list) {
				if(value.toLowerCase().startsWith(writtenValue.toLowerCase())) {
					filteredList.add(value);
				}
			}

			comboBox.hide();
			comboBox.setItems(filteredList);
			comboBox.show();
		}
	}
}