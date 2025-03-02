package com.app.summary;

import java.io.Serializable;
import java.sql.Date;

public class ReportDTO implements Serializable {
	public Long id;
	public String name;
	public Date date;
	public Integer productionShift;
	public String appearance;
	public String structre;
	public String taste;
	public String smell;
	public Boolean packaging;
	public String packageValidation;
	public Boolean accepted;
	public String user;
	public Integer userShift;
	public Integer mass1;
	public Integer mass2;
	public Integer mass3;
	public Integer mass4;
	public Integer mass5;
	public Integer mass6;
	public Integer mass7;
	public Integer mass8;
	public Integer mass9;
	public Integer mass10;
	public Double averageMass;
}