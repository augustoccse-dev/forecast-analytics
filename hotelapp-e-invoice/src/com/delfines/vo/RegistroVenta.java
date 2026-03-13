package com.delfines.vo;

import com.delfines.business.Util;

public class RegistroVenta {
	 private Integer correlativoMes;
	 private String fechaComprobante;
	 private String fechaHoraPago;
	 private String tipoComprobanteDesc;
	 private String tipoComprobante;
	 private String serieComprobante;
	 private String numeroComprobante;
	 private String tipoDocumentoDesc;
	 private String tipoDocumento;
	 private String numeroDocumento;
	 private String apenomRazonSocialCliente;
	 private Double baseImponible;
	 private Double totalIgv;
	 private Double importeTotal;
	 
	 private String sBaseImponible;
	 private String sTotalIgv;
	 private String sImporteTotal;
	 
	 
	public String getsBaseImponible() {
		return Util.format(this.baseImponible);
	}
	public void setsBaseImponible(String sBaseImponible) {
		this.sBaseImponible = sBaseImponible;
	}
	public String getsTotalIgv() {
		return Util.format(this.totalIgv);
	}
	public void setsTotalIgv(String sTotalIgv) {
		this.sTotalIgv = sTotalIgv;
	}
	public String getsImporteTotal() {
		return Util.format(this.importeTotal);
	}
	public void setsImporteTotal(String sImporteTotal) {
		this.sImporteTotal = sImporteTotal;
	}
	public Integer getCorrelativoMes() {
		return correlativoMes;
	}
	public void setCorrelativoMes(Integer correlativoMes) {
		this.correlativoMes = correlativoMes;
	}
	public String getFechaComprobante() {
		return fechaComprobante;
	}
	public void setFechaComprobante(String fechaComprobante) {
		this.fechaComprobante = fechaComprobante;
	}
	public String getFechaHoraPago() {
		return fechaHoraPago;
	}
	public void setFechaHoraPago(String fechaHoraPago) {
		this.fechaHoraPago = fechaHoraPago;
	}
	public String getTipoComprobanteDesc() {
		return tipoComprobanteDesc;
	}
	public void setTipoComprobanteDesc(String tipoComprobanteDesc) {
		this.tipoComprobanteDesc = tipoComprobanteDesc;
	}
	public String getTipoComprobante() {
		return tipoComprobante;
	}
	public void setTipoComprobante(String tipoComprobante) {
		this.tipoComprobante = tipoComprobante;
	}
	public String getSerieComprobante() {
		return serieComprobante;
	}
	public void setSerieComprobante(String serieComprobante) {
		this.serieComprobante = serieComprobante;
	}
	public String getNumeroComprobante() {
		return numeroComprobante;
	}
	public void setNumeroComprobante(String numeroComprobante) {
		this.numeroComprobante = numeroComprobante;
	}
	public String getTipoDocumentoDesc() {
		return tipoDocumentoDesc;
	}
	public void setTipoDocumentoDesc(String tipoDocumentoDesc) {
		this.tipoDocumentoDesc = tipoDocumentoDesc;
	}
	public String getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public String getNumeroDocumento() {
		return numeroDocumento;
	}
	public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}
	public String getApenomRazonSocialCliente() {
		return apenomRazonSocialCliente;
	}
	public void setApenomRazonSocialCliente(String apenomRazonSocialCliente) {
		this.apenomRazonSocialCliente = apenomRazonSocialCliente;
	}
	public Double getBaseImponible() {
		return baseImponible;
	}
	public void setBaseImponible(Double baseImponible) {
		this.baseImponible = baseImponible;
	}
	public Double getTotalIgv() {
		return totalIgv;
	}
	public void setTotalIgv(Double totalIgv) {
		this.totalIgv = totalIgv;
	}
	public Double getImporteTotal() {
		return importeTotal;
	}
	public void setImporteTotal(Double importeTotal) {
		this.importeTotal = importeTotal;
	}
}
