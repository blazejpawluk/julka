package com.app.view.controllers;

import java.io.IOException;

import org.springframework.stereotype.Controller;

import com.app.model.Product;
import com.app.service.ProductService;
import com.app.view.SceneManager;
import com.app.view.SceneType;
import com.app.view.components.PopUp;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

@Controller
public class ProductScene {
	private ProductService productService;

	@FXML
	private ComboBox<String> productComboBox;

	@FXML
	private TextField nameField;

	@FXML
	private Button deleteButton;

	@FXML
	private Label errorLabel;

	private Product chosenProduct;

	public ProductScene(ProductService productService) {
		this.productService = productService;
	}

	@FXML
	public void initialize() {
		ObservableList<String> productValues = FXCollections.observableArrayList(productService.findAllNames());
		productValues.add("dodaj");
		productComboBox.setItems(productValues);
		productComboBox.setEditable(true);
		productComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
			if(productComboBox.getItems().size() == productValues.size()) {
				productComboBox.setItems(productValues);
				productComboBox.hide();
			}

			if(productValues.contains(newValue)) {
				nameField.setEditable(true);
				if(newValue.equals("dodaj")) {
					chosenProduct = null;
					nameField.setText("");
					deleteButton.setVisible(false);
				} else {
					chosenProduct = productService.findProductByName(newValue);
					nameField.setText(newValue);
					deleteButton.setVisible(true);
				}
			}

			errorLabel.setVisible(false);
		});
		productComboBox.getEditor().setOnKeyTyped(keyEvent -> {
			filterList(productComboBox, productValues);
			errorLabel.setVisible(false);
		});

		nameField.setEditable(false);
		nameField.setOnKeyPressed(keyEvent -> {
			errorLabel.setVisible(false);
		});

		deleteButton.setVisible(false);

		errorLabel.setVisible(false);
	}

	@FXML
	public void handleSave() {
		String errorMsg = "";

		if(nameField.getText() == null || nameField.getText().equals("")) {
			errorMsg += "Nazwa nie może być pusta.";
		} else {
			try {
				if(chosenProduct == null) {
					chosenProduct = new Product();
					chosenProduct.setName(nameField.getText());
					productService.saveProduct(chosenProduct);
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Zapisano nowy produkt: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.PRODUCTS);
				} else {
					productService.updateProduct(chosenProduct, nameField.getText());
					new PopUp(AlertType.INFORMATION, "Sukces", "Zapisano", "Edytowano produkt: " + nameField.getText());
					SceneManager.getInstance().setScene(SceneType.PRODUCTS);
				}
			} catch(IOException e) {
				e.printStackTrace();
			} catch(Exception e) {
				errorMsg += "Produkt o takiej nazwie znajduje się już w bazie.";
			}
		}


		if(!errorMsg.equals("")) {
			errorLabel.setText(errorMsg);
			errorLabel.setVisible(true);
		}
	}

	@FXML
	public void handleDelete() {
		try {
			productService.deleteProduct(chosenProduct);
			new PopUp(AlertType.INFORMATION, "Sukces", "Usunięto", "Usunięto produkt: " + nameField.getText());
			SceneManager.getInstance().setScene(SceneType.PRODUCTS);
		} catch(IOException e) {
			e.printStackTrace();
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