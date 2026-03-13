package com.delfines.vo;

public class QRComprobante {
	
	private Integer idComprobante;
	private String ruc;
	private String tipoDocumento;
	private String serie;
	private String numero;
	private String montoTotalIgv;
	private String montoTotalComprobante;
	private String fechaEmision;
	private String tipoDocumentoAdquiriente;
	private String numeroDocumentoAdquiriente;
	private String valorResumen;
	
	private String anioEmision;
	private String mesEmision;
	private String diaEmision;
	private String xmlName;
	
	public String getXmlName() {
		return xmlName;
	}
	public void setXmlName(String xmlName) {
		this.xmlName = xmlName;
	}
	public String getAnioEmision() {
		return anioEmision;
	}
	public void setAnioEmision(String anioEmision) {
		this.anioEmision = anioEmision;
	}
	public String getMesEmision() {
		return mesEmision;
	}
	public void setMesEmision(String mesEmision) {
		this.mesEmision = mesEmision;
	}
	public String getDiaEmision() {
		return diaEmision;
	}
	public void setDiaEmision(String diaEmision) {
		this.diaEmision = diaEmision;
	}
	public Integer getIdComprobante() {
		return idComprobante;
	}
	public void setIdComprobante(Integer idComprobante) {
		this.idComprobante = idComprobante;
	}
	
	public String getRuc() {
		return ruc;
	}
	public void setRuc(String ruc) {
		this.ruc = ruc;
	}
	public String getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public String getSerie() {
		return serie;
	}
	public void setSerie(String serie) {
		this.serie = serie;
	}
	public String getNumero() {
		return numero;
	}
	public void setNumero(String numero) {
		this.numero = numero;
	}
	public String getMontoTotalIgv() {
		return montoTotalIgv;
	}
	public void setMontoTotalIgv(String montoTotalIgv) {
		this.montoTotalIgv = montoTotalIgv;
	}
	public String getMontoTotalComprobante() {
		return montoTotalComprobante;
	}
	public void setMontoTotalComprobante(String montoTotalComprobante) {
		this.montoTotalComprobante = montoTotalComprobante;
	}
	public String getFechaEmision() {
		return fechaEmision;
	}
	public void setFechaEmision(String fechaEmision) {
		this.fechaEmision = fechaEmision;
	}
	public String getTipoDocumentoAdquiriente() {
		return tipoDocumentoAdquiriente;
	}
	public void setTipoDocumentoAdquiriente(String tipoDocumentoAdquiriente) {
		this.tipoDocumentoAdquiriente = tipoDocumentoAdquiriente;
	}
	public String getNumeroDocumentoAdquiriente() {
		return numeroDocumentoAdquiriente;
	}
	public void setNumeroDocumentoAdquiriente(String numeroDocumentoAdquiriente) {
		this.numeroDocumentoAdquiriente = numeroDocumentoAdquiriente;
	}
	public String getValorResumen() {
		return valorResumen;
	}
	public void setValorResumen(String valorResumen) {
		this.valorResumen = valorResumen;
	}
	
}
