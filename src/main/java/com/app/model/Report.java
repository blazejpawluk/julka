package com.app.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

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

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

	@Column(name = "user_shift")
	private String userShift;

	public void setDate(Date date) {
		this.date = date;
	}

	public void setProductionShift(String productionShift) {
		this.productionShift = productionShift;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public void setAppearance(String appearance) {
		this.appearance = appearance;
	}

	public void setStructure(String structure) {
		this.structure = structure;
	}

	public void setTaste(String taste) {
		this.taste = taste;
	}

	public void setSmell(String smell) {
		this.smell = smell;
	}

	public void setPackaging(Boolean packaging) {
		this.packaging = packaging;
	}

	public void setPackageValidity(String packageValidity) {
		this.packageValidity = packageValidity;
	}

	public void setAccepted(Boolean accepted) {
		this.accepted = accepted;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public void setUserShift(String userShift) {
		this.userShift = userShift;
	}
}