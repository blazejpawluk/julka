package com.app.view.controllers;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.Optional;

import org.springframework.stereotype.Controller;

import com.app.App;
import com.app.model.Report;
import com.app.model.ReportMasses;
import com.app.service.AppearanceService;
import com.app.service.PackageValidityService;
import com.app.service.ProductService;
import com.app.service.ReportMassesService;
import com.app.service.ReportService;
import com.app.service.SmellService;
import com.app.service.StructureService;
import com.app.service.TasteService;
import com.app.service.UserService;
import com.app.storage.MassesStorage;
import com.app.storage.SceneStorage;
import com.app.validators.DateValidator;
import com.app.validators.MassesValidator;
import com.app.validators.ProductValidator;
import com.app.validators.PropertyValidator;
import com.app.validators.ShiftValidator;
import com.app.view.SceneManager;
import com.app.view.SceneType;
import com.app.view.components.PopUp;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.VBox;

@Controller
public class ReportScene {
	private ProductService productService;
	private AppearanceService appearanceService;
	private StructureService structureService;
	private TasteService tasteService;
	private SmellService smellService;
	private PackageValidityService packageValidityService;
	private UserService userService;
	private ReportService reportService;
	private ReportMassesService reportMassesService;

	@FXML
	private VBox content;

	@FXML
	private DatePicker datePicker;

	@FXML
	private ComboBox<String> productionShiftComboBox;

	@FXML
	private ComboBox<String> productComboBox;

	@FXML
	private ComboBox<String> appearanceComboBox;

	@FXML
	private TextField appearanceOtherField;

	@FXML
	private ComboBox<String> structureComboBox;

	@FXML
	private TextField structureOtherField;

	@FXML
	private ComboBox<String> tasteComboBox;

	@FXML
	private TextField tasteOtherField;

	@FXML
	private ComboBox<String> smellComboBox;

	@FXML
	private TextField smellOtherField;

	@FXML
	private CheckBox packagingCheckBox;

	@FXML
	private ComboBox<String> packageValidityComboBox;

	@FXML
	private TextField packageValidityOtherField;

	@FXML
	private TextField userField;

	@FXML
	private ComboBox<String> userShiftComboBox;

	@FXML
	private CheckBox acceptedCheckBox;

	@FXML
	private Label errorLabel;

	private String otherAppearance;
	private String otherStructure;
	private String otherTaste;
	private String otherSmell;
	private String chosenPakcageValidity;
	private String otherPackageValidity;

	public ReportScene(ProductService productService, AppearanceService appearanceService, StructureService structureService, TasteService tasteService, SmellService smellService, PackageValidityService packageValidityService, UserService userService, ReportService reportService, ReportMassesService reportMassesService) {
		this.productService = productService;
		this.appearanceService = appearanceService;
		this.structureService = structureService;
		this.tasteService = tasteService;
		this.smellService = smellService;
		this.packageValidityService = packageValidityService;
		this.userService = userService;
		this.reportService = reportService;
		this.reportMassesService = reportMassesService;
	}

	@FXML
	public void initialize() {
		SceneStorage.reportScene = null;
		SceneStorage.massScene = null;

		datePicker.setValue(LocalDate.now());

		ObservableList<String> productionShiftValues = FXCollections.observableArrayList("1", "2", "3");
		productionShiftComboBox.setItems(productionShiftValues);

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

		ObservableList<String> appearanceValues = FXCollections.observableArrayList(appearanceService.findAllNames());
		appearanceValues.add("inny");
		appearanceComboBox.setItems(appearanceValues);
		appearanceComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(newValue.equals("inny")) {
				appearanceOtherField.setDisable(false);
			} else {
				appearanceOtherField.setDisable(true);
			}
		});

		appearanceOtherField.setDisable(true);
		appearanceOtherField.setPromptText("jaki?");
		otherAppearance = "";
		appearanceOtherField.disableProperty().addListener((obs, oldValue, newValue) -> {
			if(newValue) {
				otherAppearance = appearanceOtherField.getText();
				appearanceOtherField.clear();
			} else {
				appearanceOtherField.setText(otherAppearance);
			}
		});

		ObservableList<String> structureValues = FXCollections.observableArrayList(structureService.findAllNames());
		structureValues.add("inna");
		structureComboBox.setItems(structureValues);
		structureComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(newValue.equals("inna")) {
				structureOtherField.setDisable(false);
			} else {
				structureOtherField.setDisable(true);
			}
		});

		structureOtherField.setDisable(true);
		structureOtherField.setPromptText("jaka?");
		otherStructure = "";
		structureOtherField.disableProperty().addListener((obs, oldValue, newValue) -> {
			if(newValue) {
				otherStructure = structureOtherField.getText();
				structureOtherField.clear();
			} else {
				structureOtherField.setText(otherStructure);
			}
		});

		ObservableList<String> tasteValues = FXCollections.observableArrayList(tasteService.findAllNames());
		tasteValues.add("inny");
		tasteComboBox.setItems(tasteValues);
		tasteComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(newValue.equals("inny")) {
				tasteOtherField.setDisable(false);
			} else {
				tasteOtherField.setDisable(true);
			}
		});

		tasteOtherField.setDisable(true);
		tasteOtherField.setPromptText("jaki?");
		otherTaste = "";
		tasteOtherField.disableProperty().addListener((obs, oldValue, newValue) -> {
			if(newValue) {
				otherTaste = tasteOtherField.getText();
				tasteOtherField.clear();
			} else {
				tasteOtherField.setText(otherTaste);
			}
		});

		ObservableList<String> smellValues = FXCollections.observableArrayList(smellService.findAllNames());
		smellValues.add("inny");
		smellComboBox.setItems(smellValues);
		smellComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(newValue.equals("inny")) {
				smellOtherField.setDisable(false);
			} else {
				smellOtherField.setDisable(true);
			}
		});

		smellOtherField.setDisable(true);
		smellOtherField.setPromptText("jaki?");
		otherSmell = "";
		smellOtherField.disableProperty().addListener((obs, oldValue, newValue) -> {
			if(newValue) {
				otherSmell = smellOtherField.getText();
				smellOtherField.clear();
			} else {
				smellOtherField.setText(otherSmell);
			}
		});

		chosenPakcageValidity = "";
		otherPackageValidity = "";
		packagingCheckBox.setOnAction(event -> {
			if(packagingCheckBox.isSelected()) {
				packageValidityComboBox.setDisable(false);
				packageValidityComboBox.setValue(chosenPakcageValidity);
				if(chosenPakcageValidity.equals("inne")) {
					packageValidityOtherField.setText(otherPackageValidity);
				}
			} else {
				chosenPakcageValidity = packageValidityComboBox.getValue();
				if(chosenPakcageValidity.equals("inne")) {
					otherPackageValidity = packageValidityOtherField.getText();
				}
				packageValidityComboBox.setDisable(true);
				packageValidityComboBox.setValue("");
			}
		});

		packageValidityComboBox.setDisable(true);
		ObservableList<String> packageValidityValues = FXCollections.observableArrayList(packageValidityService.findAllNames());
		packageValidityValues.add("inne");
		packageValidityComboBox.setItems(packageValidityValues);
		packageValidityComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(newValue.equals("inne")) {
				packageValidityOtherField.setDisable(false);
			} else {
				packageValidityOtherField.setDisable(true);
			}
		});

		packageValidityOtherField.setDisable(true);
		packageValidityOtherField.setPromptText("jakie?");
		packageValidityOtherField.disableProperty().addListener((obs, oldValue, newValue) -> {
			if(newValue) {
				otherPackageValidity = packageValidityOtherField.getText();
				packageValidityOtherField.clear();
			} else {
				packageValidityOtherField.setText(otherPackageValidity);
			}
		});

		userField.setEditable(false);
		userField.setText(userService.getUserName(App.userId));

		ObservableList<String> userShiftValues = FXCollections.observableArrayList("1", "2", "3");
		userShiftComboBox.setItems(userShiftValues);

		errorLabel.setVisible(false);
		
		Platform.runLater(() -> {
			SceneStorage.reportScene = errorLabel.getScene();
		});

		if (App.report != null) {
			datePicker.setValue(Optional.ofNullable(App.report.getDate()).map(Date::toLocalDate).orElse(LocalDate.now()));
			
			productionShiftComboBox.setValue(App.report.getProductionShift());
			
			productComboBox.setValue(App.report.getProduct());

			if (appearanceValues.contains(App.report.getAppearance())) {
				appearanceComboBox.setValue(App.report.getAppearance());
			} else {
				appearanceComboBox.setValue("inny");
				appearanceOtherField.setText(App.report.getAppearance());
			}

			if (structureValues.contains(App.report.getStructure())) {
				structureComboBox.setValue(App.report.getStructure());
			} else {
				structureComboBox.setValue("inna");
				structureOtherField.setText(App.report.getStructure());
			}

			if (tasteValues.contains(App.report.getTaste())) {
				tasteComboBox.setValue(App.report.getTaste());
			} else {
				tasteComboBox.setValue("inny");
				tasteOtherField.setText(App.report.getTaste());
			}

			if (smellValues.contains(App.report.getSmell())) {
				smellComboBox.setValue(App.report.getSmell());
			} else {
				smellComboBox.setValue("inny");
				smellOtherField.setText(App.report.getSmell());
			}

			packagingCheckBox.setSelected(App.report.getPackaging());
			
			packageValidityComboBox.setDisable(!App.report.getPackaging());
			if (App.report.getPackaging()) {
				if (packageValidityValues.contains(App.report.getPackageValidity())) {
					packageValidityComboBox.setValue(App.report.getPackageValidity());
				} else {
					packageValidityComboBox.setValue("inne");
					packageValidityOtherField.setText(App.report.getPackageValidity());
				}
			}

			userShiftComboBox.setValue(App.report.getUserShift());

			acceptedCheckBox.setSelected(App.report.getAccepted());
		}
	}

	@FXML
	public void inputMasses() {
		SceneManager manager = SceneManager.getInstance();
		SceneStorage.reportScene = manager.getStage().getScene();
		if(SceneStorage.massScene == null) {
			try {
				manager.setScene(SceneType.MASS);
			} catch(IOException e) {
				e.printStackTrace();
			}
		} else {
			manager.getStage().setScene(SceneStorage.massScene);
			manager.getStage().setTitle(SceneType.MASS.stageName);
		}
	}

	@FXML
	public void saveReport() {
		Report report = new Report();
		if (App.report != null) report = App.report;
		String errorMsg = "";

		try {report.setDate(DateValidator.format(datePicker));} 
		catch (IllegalArgumentException e) {errorMsg += e.getMessage();}
		try {report.setProductionShift(ShiftValidator.format(productionShiftComboBox));} 
		catch (IllegalArgumentException e) {errorMsg += "Pole zmiana produkcyjna " + e.getMessage();}
		try {report.setProduct(ProductValidator.format(productComboBox, productService));} 
		catch (IllegalArgumentException e) {errorMsg += e.getMessage();}
		try {report.setAppearance(PropertyValidator.format(appearanceComboBox, appearanceOtherField));} 
		catch (IllegalArgumentException e) {errorMsg += "Pole wygląd zewnętrzny" + e.getMessage();}
		try {report.setStructure(PropertyValidator.format(structureComboBox, structureOtherField));} 
		catch (IllegalArgumentException e) {errorMsg += "Pole struktura miękiszu" + e.getMessage();}
		try {report.setTaste(PropertyValidator.format(tasteComboBox, tasteOtherField));} 
		catch (IllegalArgumentException e) {errorMsg += "Pole smak" + e.getMessage();}
		try {report.setSmell(PropertyValidator.format(smellComboBox, smellOtherField));} 
		catch (IllegalArgumentException e) {errorMsg += "Pole zapach" + e.getMessage();}
		report.setPackaging(packagingCheckBox.isSelected());
		try {report.setPackageValidity(packagingCheckBox.isSelected() ? PropertyValidator.format(packageValidityComboBox, packageValidityOtherField) : null);} 
		catch (IllegalArgumentException e) {errorMsg += "Pole poprawność opakowania" + e.getMessage();}
		report.setAccepted(acceptedCheckBox.isSelected());
		report.setUser(userService.findById(App.userId).getName() + " " + userService.findById(App.userId).getSurname());
		try {report.setUserShift(ShiftValidator.format(userShiftComboBox));} 
		catch(IllegalArgumentException e) {errorMsg += "Pole zmiana technologa " + e.getMessage();}
		try {MassesValidator.check();} 
		catch(IllegalArgumentException e) {errorMsg += e.getMessage();}

		if(!errorMsg.equals("")) {
			errorLabel.setVisible(true);
			errorLabel.setText(errorMsg);
		} else {
			try {
				report = reportService.saveReport(report);
				if (App.report != null) reportMassesService.deleteByReport(App.report);

				for(int i = 0; i < 10; i++) {
					ReportMasses masses = new ReportMasses();
					masses.setReport(report);
					masses.setValueNumber(i+1);
					masses.setValue(MassesStorage.values[i]);

					reportMassesService.save(masses);
				}

				new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Raport został zapisany do bazy danych");
				App.report = null;
				for (int i = 0; i < 10; i++) MassesStorage.values[i] = null;
				SceneManager.getInstance().setScene(SceneType.REPORT);
			} catch(Exception e) {
				System.out.println(e);
				errorLabel.setVisible(true);
				errorLabel.setText("Raport dla tego produktu, z tego dnia, z tej zmiany i o tym samym opakowaniu został już dodany");
			}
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