package com.app.view;

public enum SceneType {
	LOGIN("Logowanie", "/fxml/login.fxml", 400, 400), 
	REPORT("Ocena wyrobu gotowego", "/fxml/report.fxml", 500, 500), 
	MASS("Ocena wyrobu gotowego: pomiar masy", "/fxml/mass.fxml", 500, 500), 
	ACCOUNT("Konto", "/fxml/account.fxml", 500, 500), 
	CHANGE_PASSWORD("Konto: zmiana hasła", "/fxml/changePassword.fxml", 500, 500),
	SUMMARY("Podsumowanie raportów", "/fxml/summary.fxml", 500, 500),
	BASE("Baza danych", "/fxml/base.fxml", 500, 500),
	PRODUCTS("Baza danych: produkty", "/fxml/product.fxml", 500, 500),
	APPEARANCE("Baza danych: wygląd zewnętrzny", "/fxml/appearance.fxml", 500, 500),
	STRUCTURE("Baza danych: struktura miękiszu", "/fxml/structure.fxml", 500, 500),
	TASTE("Baza danych: smak", "/fxml/taste.fxml", 500, 500),
	SMELL("Baza danych: zapach", "/fxml/smell.fxml", 500, 500),
	PACKAGING("Baza danych: poprawność opakowania", "/fxml/packaging.fxml", 500, 500),
	USERS("Baza danych: pracownicy", "/fxml/users.fxml", 500, 500);

	public String stageName;
	public String fxmlFile;
	public int minHeight;
	public int minWidth;

	private SceneType(String stageName, String fxmlFile, int minHeight, int minWidth) {
		this.stageName = stageName;
		this.fxmlFile = fxmlFile;
		this.minHeight = minHeight;
		this.minWidth = minWidth;
	}
}