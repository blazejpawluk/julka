package com.app.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "reports")
public class Report {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "report_id", nullable = false)
	private Long id;
	
	@Column(name = "date", nullable = false)
	private Date date;

	@Column(name = "production_shift", nullable = false)
	private String productionShift;

    @Column(name = "product_name", nullable = false)
    private String product;

	@Column(name = "appearance")
	private String appearance;

	@Column(name = "structure")
	private String structure;

	@Column(name = "taste")
	private String taste;

	@Column(name = "smell")
	private String smell;

	@Column(name = "packaging", nullable = false)
	private Boolean packaging;

	@Column(name = "package_validation")
	private String packageValidity;

	@Column(name = "accepted")
	private Boolean accepted;

	@Column(name = "user")
    private String user;

	@Column(name = "user_shift")
	private String userShift;

	public void setDate(Date date) {
		this.date = date;
	}

	public Date getDate() {
		return date;
	}

	public void setProductionShift(String productionShift) {
		this.productionShift = productionShift;
	}

	public String getProductionShift() {
		return productionShift;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public String getProduct() {
		return product;
	}

	public void setAppearance(String appearance) {
		this.appearance = appearance;
	}

	public String getAppearance() {
		return appearance;
	}

	public void setStructure(String structure) {
		this.structure = structure;
	}

	public String getStructure() {
		return structure;
	}

	public void setTaste(String taste) {
		this.taste = taste;
	}

	public String getTaste() {
		return taste;
	}

	public void setSmell(String smell) {
		this.smell = smell;
	}

	public String getSmell() {
		return smell;
	}

	public void setPackaging(Boolean packaging) {
		this.packaging = packaging;
	}

	public Boolean getPackaging() {
		return packaging;
	}

	public void setPackageValidity(String packageValidity) {
		this.packageValidity = packageValidity;
	}

	public String getPackageValidity() {
		return packageValidity;
	}

	public void setAccepted(Boolean accepted) {
		this.accepted = accepted;
	}

	public Boolean getAccepted() {
		return accepted;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getUser() {
		return user;
	}

	public void setUserShift(String userShift) {
		this.userShift = userShift;
	}

	public String getUserShift() {
		return userShift;
	}
}