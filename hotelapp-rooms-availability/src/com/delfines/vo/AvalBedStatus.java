package com.delfines.vo;

import com.delfines.business.Util;

public class AvalBedStatus {
	
	private Integer n;
	private String businssDate;
	private String diaSemana;
	
	private Integer avalCat0;
	private Integer avalCat1;
	private Integer avalCat2;
	private Integer avalCat3;
	private Integer avalCat4;
	
	private Integer ocupCat0;
	private Integer ocupCat1;
	private Integer ocupCat2;
	private Integer ocupCat3;
	private Integer ocupCat4;
	
	private Integer capacity;
	private Integer ocupability;
	private Integer availability;
	
	private Integer avalBeds;
	private Integer ocupBeds;
	
	public Integer getAvalBeds() {
		return avalCat1+avalCat2+avalCat3+avalCat4;
	}
	
	public Integer getOcupBeds() {
		return ocupCat1+ocupCat2+ocupCat3+ocupCat4;
	}
	
	public Integer getAvalCat0() {
		return avalCat0;
	}
	public void setAvalCat0(Integer avalCat0) {
		this.avalCat0 = avalCat0;
	}
	public Integer getAvalCat1() {
		return avalCat1;
	}
	public void setAvalCat1(Integer avalCat1) {
		this.avalCat1 = avalCat1;
	}
	public Integer getAvalCat2() {
		return avalCat2;
	}
	public void setAvalCat2(Integer avalCat2) {
		this.avalCat2 = avalCat2;
	}
	public Integer getAvalCat3() {
		return avalCat3;
	}
	public void setAvalCat3(Integer avalCat3) {
		this.avalCat3 = avalCat3;
	}
	public Integer getAvalCat4() {
		return avalCat4;
	}
	public void setAvalCat4(Integer avalCat4) {
		this.avalCat4 = avalCat4;
	}
	
	
	public Integer getN() {
		return n;
	}
	public void setN(Integer n) {
		this.n = n;
	}
	public String getBusinssDate() {
		return businssDate;
	}
	public void setBusinssDate(String businssDate) {
		this.businssDate = businssDate;
	}
	public String getDiaSemana() {
		return diaSemana;
	}
	public void setDiaSemana(String diaSemana) {
		this.diaSemana = diaSemana;
	}
	
	public Integer getCapacity() {
		return capacity;
	}
	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}
	public Integer getOcupability() {
		return ocupability;
	}
	public void setOcupability(Integer ocupability) {
		this.ocupability = ocupability;
	}

	public Integer getAvailability() {
		return availability;
	}
	public void setAvailability(Integer availability) {
		this.availability = availability;
	}
	
	public Integer getOcupCat0() {
		return ocupCat0;
	}

	public void setOcupCat0(Integer ocupCat0) {
		this.ocupCat0 = ocupCat0;
	}

	public Integer getOcupCat1() {
		return ocupCat1;
	}

	public void setOcupCat1(Integer ocupCat1) {
		this.ocupCat1 = ocupCat1;
	}

	public Integer getOcupCat2() {
		return ocupCat2;
	}

	public void setOcupCat2(Integer ocupCat2) {
		this.ocupCat2 = ocupCat2;
	}

	public Integer getOcupCat3() {
		return ocupCat3;
	}

	public void setOcupCat3(Integer ocupCat3) {
		this.ocupCat3 = ocupCat3;
	}

	public Integer getOcupCat4() {
		return ocupCat4;
	}

	public void setOcupCat4(Integer ocupCat4) {
		this.ocupCat4 = ocupCat4;
	}
	
}
