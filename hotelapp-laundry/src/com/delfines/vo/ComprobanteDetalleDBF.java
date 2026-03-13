package com.delfines.vo;

public class ComprobanteDetalleDBF {
	//DBF
	private String numeroComprobante;
	private String fechaComprobanteYYMMDD;
	private String tipoComprobante;
	private String fechaComprobanteDDMMYYYY;
	
	private Double totalLineaMN;
	private Double igvMN;
	private Double subtotalMN;
	private Double totalLineaUS;
	private Double igvUS;
	private Double subtotalUS;
	
	private String nroDocumentoCliente;
	private String denominacionCliente;
	
	private String ccompro;
	private String fechaComprobanteMMDDYYYY;
	
	public String getNumeroComprobante() {
		return numeroComprobante;
	}
	public void setNumeroComprobante(String numeroComprobante) {
		this.numeroComprobante = numeroComprobante;
	}
	public String getFechaComprobanteYYMMDD() {
		return fechaComprobanteYYMMDD;
	}
	public void setFechaComprobanteYYMMDD(String fechaComprobanteYYMMDD) {
		this.fechaComprobanteYYMMDD = fechaComprobanteYYMMDD;
	}
	public String getTipoComprobante() {
		return tipoComprobante;
	}
	public void setTipoComprobante(String tipoComprobante) {
		this.tipoComprobante = tipoComprobante;
	}
	public String getFechaComprobanteDDMMYYYY() {
		return fechaComprobanteDDMMYYYY;
	}
	public void setFechaComprobanteDDMMYYYY(String fechaComprobanteDDMMYYYY) {
		this.fechaComprobanteDDMMYYYY = fechaComprobanteDDMMYYYY;
	}
	public Double getTotalLineaMN() {
		return totalLineaMN;
	}
	public void setTotalLineaMN(Double totalLineaMN) {
		this.totalLineaMN = totalLineaMN;
	}
	public Double getIgvMN() {
		return igvMN;
	}
	public void setIgvMN(Double igvMN) {
		this.igvMN = igvMN;
	}
	public Double getSubtotalMN() {
		return subtotalMN;
	}
	public void setSubtotalMN(Double subtotalMN) {
		this.subtotalMN = subtotalMN;
	}
	public Double getTotalLineaUS() {
		return totalLineaUS;
	}
	public void setTotalLineaUS(Double totalLineaUS) {
		this.totalLineaUS = totalLineaUS;
	}
	public Double getIgvUS() {
		return igvUS;
	}
	public void setIgvUS(Double igvUS) {
		this.igvUS = igvUS;
	}
	public Double getSubtotalUS() {
		return subtotalUS;
	}
	public void setSubtotalUS(Double subtotalUS) {
		this.subtotalUS = subtotalUS;
	}
	public String getNroDocumentoCliente() {
		return nroDocumentoCliente;
	}
	public void setNroDocumentoCliente(String nroDocumentoCliente) {
		this.nroDocumentoCliente = nroDocumentoCliente;
	}
	public String getDenominacionCliente() {
		return denominacionCliente;
	}
	public void setDenominacionCliente(String denominacionCliente) {
		this.denominacionCliente = denominacionCliente;
	}
	public String getCcompro() {
		return ccompro;
	}
	public void setCcompro(String ccompro) {
		this.ccompro = ccompro;
	}
	public String getFechaComprobanteMMDDYYYY() {
		return fechaComprobanteMMDDYYYY;
	}
	public void setFechaComprobanteMMDDYYYY(String fechaComprobanteMMDDYYYY) {
		this.fechaComprobanteMMDDYYYY = fechaComprobanteMMDDYYYY;
	}
	
	
	
}
