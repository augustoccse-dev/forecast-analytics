package com.delfines.vo;

import com.delfines.business.Util;

public class GttKardexVo {
	
	private Integer idGttKardex;
	private String fechaRegistro;
	private Integer cantidad;
	private String fechaInicio;
	private String fechaFin;
	private Integer idEstablecimiento;
	private String establecimiento;
	
	private Double sumLastCstTotSldFin;
	private Double ajusteLastCstTotSldFin;
	private Double lastCstTotSldFin;
	
	private String sSumLastCstTotSldFin;
	private String sAjusteLastCstTotSldFin;
	private String sLastCstTotSldFin;
	
	
	private Integer idKst;
	
	public Integer getIdKst() {
		return idKst;
	}
	public void setIdKst(Integer idKst) {
		this.idKst = idKst;
	}
	public String getsSumLastCstTotSldFin() {
		return Util.format(sumLastCstTotSldFin);
	}
	public String getsAjusteLastCstTotSldFin() {
		return Util.format(ajusteLastCstTotSldFin);
	}
	public String getsLastCstTotSldFin() {
		return Util.format(lastCstTotSldFin);
	}
	
	public Double getSumLastCstTotSldFin() {
		return sumLastCstTotSldFin;
	}
	public void setSumLastCstTotSldFin(Double sumLastCstTotSldFin) {
		this.sumLastCstTotSldFin = sumLastCstTotSldFin;
	}
	public Double getAjusteLastCstTotSldFin() {
		return ajusteLastCstTotSldFin;
	}
	public void setAjusteLastCstTotSldFin(Double ajusteLastCstTotSldFin) {
		this.ajusteLastCstTotSldFin = ajusteLastCstTotSldFin;
	}
	
	public Double getLastCstTotSldFin() {
		return lastCstTotSldFin;
	}
	public void setLastCstTotSldFin(Double lastCstTotSldFin) {
		this.lastCstTotSldFin = lastCstTotSldFin;
	}
	public Integer getIdGttKardex() {
		return idGttKardex;
	}
	public void setIdGttKardex(Integer idGttKardex) {
		this.idGttKardex = idGttKardex;
	}
	public String getFechaRegistro() {
		return fechaRegistro;
	}
	public void setFechaRegistro(String fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
	public Integer getCantidad() {
		return cantidad;
	}
	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
	public String getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	public Integer getIdEstablecimiento() {
		return idEstablecimiento;
	}
	public void setIdEstablecimiento(Integer idEstablecimiento) {
		this.idEstablecimiento = idEstablecimiento;
	}
	public String getEstablecimiento() {
		return establecimiento;
	}
	public void setEstablecimiento(String establecimiento) {
		this.establecimiento = establecimiento;
	}
	
}
