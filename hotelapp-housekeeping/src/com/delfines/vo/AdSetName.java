package com.delfines.vo;

public class AdSetName {
	private Integer id;
	private String denominacion;
	private String estado;
	private String descripcion;
	private Integer idSubArea;
	private Integer idArea;
	private String subArea;
	private String area;
	private Double precioPaxAdulto;
	private Double precioPaxNinyo;
	
	private Integer esIndividual;
	
	public Integer getEsIndividual() {
		return esIndividual;
	}
	public void setEsIndividual(Integer esIndividual) {
		this.esIndividual = esIndividual;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getDenominacion() {
		return denominacion;
	}
	public void setDenominacion(String denominacion) {
		this.denominacion = denominacion;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Integer getIdSubArea() {
		return idSubArea;
	}
	public void setIdSubArea(Integer idSubArea) {
		this.idSubArea = idSubArea;
	}
	public Integer getIdArea() {
		return idArea;
	}
	public void setIdArea(Integer idArea) {
		this.idArea = idArea;
	}
	public String getSubArea() {
		return subArea;
	}
	public void setSubArea(String subArea) {
		this.subArea = subArea;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public Double getPrecioPaxAdulto() {
		return precioPaxAdulto;
	}
	public void setPrecioPaxAdulto(Double precioPaxAdulto) {
		this.precioPaxAdulto = precioPaxAdulto;
	}
	public Double getPrecioPaxNinyo() {
		return precioPaxNinyo;
	}
	public void setPrecioPaxNinyo(Double precioPaxNinyo) {
		this.precioPaxNinyo = precioPaxNinyo;
	}
}
