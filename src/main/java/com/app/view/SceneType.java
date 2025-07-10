package com.app.view;

public enum SceneType {
	LOGIN("Logowanie", "/fxml/login.fxml", 400, 400), 
	REPORT("Ocena wyrobu gotowego", "/fxml/report.fxml", 600, 600), 
	REPORT_LIST("Lista dziejszych raportów", "/fxml/reportList.fxml", 600, 600), 
	MASS("Ocena wyrobu gotowego: pomiar masy", "/fxml/mass.fxml", 600, 600), 
	ACCOUNT("Konto", "/fxml/account.fxml", 600, 600), 
	CHANGE_PASSWORD("Konto: zmiana hasła", "/fxml/changePassword.fxml", 600, 600),
	SUMMARY("Podsumowanie raportów", "/fxml/summary.fxml", 600, 600),
	BASE("Baza danych", "/fxml/base.fxml", 600, 600),
	PRODUCTS("Baza danych: produkty", "/fxml/product.fxml", 600, 600),
	APPEARANCE("Baza danych: wygląd zewnętrzny", "/fxml/appearance.fxml", 600, 600),
	STRUCTURE("Baza danych: struktura miękiszu", "/fxml/structure.fxml", 600, 600),
	TASTE("Baza danych: smak", "/fxml/taste.fxml", 600, 600),
	SMELL("Baza danych: zapach", "/fxml/smell.fxml", 600, 600),
	PACKAGING("Baza danych: poprawność opakowania", "/fxml/packaging.fxml", 600, 600),
	USERS("Baza danych: pracownicy", "/fxml/users.fxml", 600, 600);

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