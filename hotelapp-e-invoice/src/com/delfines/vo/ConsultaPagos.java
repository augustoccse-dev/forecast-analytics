package com.delfines.vo;

import com.delfines.business.Util;

public class ConsultaPagos {
	private Integer idPago;
	private Integer idComprobante;
	private String tipoDocumento;
	private String nroDocumento;
	private String denominacionCliente;
	private String fechaComprobante;
	private String numeroComprobante;
	private String denominacionFormaPago;
	private String denominacionTipoTarjeta;
	private String numeroTarjeta;
	private String denominacionTipoMoneda;
	private String fechaHoraPago;
	
	private Double montoPago;
	
	private String formatMontoPago;
	
	private String usuario;
	
	private Integer seqMes;
	
	private Integer idTipoComprobante;
	
	
	public Integer getIdTipoComprobante() {
		return idTipoComprobante;
	}

	public void setIdTipoComprobante(Integer idTipoComprobante) {
		this.idTipoComprobante = idTipoComprobante;
	}

	public Integer getIdComprobante() {
		return idComprobante;
	}

	public void setIdComprobante(Integer idComprobante) {
		this.idComprobante = idComprobante;
	}
	
	public Integer getSeqMes() {
		return seqMes;
	}

	public void setSeqMes(Integer seqMes) {
		this.seqMes = seqMes;
	}

	public String getFormatMontoPago() {
		return Util.format(montoPago);
	}
	
	public Integer getIdPago() {
		return idPago;
	}
	public void setIdPago(Integer idPago) {
		this.idPago = idPago;
	}
	public String getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public String getNroDocumento() {
		return nroDocumento;
	}
	public void setNroDocumento(String nroDocumento) {
		this.nroDocumento = nroDocumento;
	}
	public String getDenominacionCliente() {
		return denominacionCliente;
	}
	public void setDenominacionCliente(String denominacionCliente) {
		this.denominacionCliente = denominacionCliente;
	}
	public String getFechaComprobante() {
		return fechaComprobante;
	}
	public void setFechaComprobante(String fechaComprobante) {
		this.fechaComprobante = fechaComprobante;
	}
	public String getNumeroComprobante() {
		return numeroComprobante;
	}
	public void setNumeroComprobante(String numeroComprobante) {
		this.numeroComprobante = numeroComprobante;
	}
	public String getDenominacionFormaPago() {
		return denominacionFormaPago;
	}
	public void setDenominacionFormaPago(String denominacionFormaPago) {
		this.denominacionFormaPago = denominacionFormaPago;
	}
	public String getDenominacionTipoTarjeta() {
		return denominacionTipoTarjeta;
	}
	public void setDenominacionTipoTarjeta(String denominacionTipoTarjeta) {
		this.denominacionTipoTarjeta = denominacionTipoTarjeta;
	}
	public String getNumeroTarjeta() {
		return numeroTarjeta;
	}
	public void setNumeroTarjeta(String numeroTarjeta) {
		this.numeroTarjeta = numeroTarjeta;
	}
	public String getDenominacionTipoMoneda() {
		return denominacionTipoMoneda;
	}
	public void setDenominacionTipoMoneda(String denominacionTipoMoneda) {
		this.denominacionTipoMoneda = denominacionTipoMoneda;
	}
	public String getFechaHoraPago() {
		return fechaHoraPago;
	}
	public void setFechaHoraPago(String fechaHoraPago) {
		this.fechaHoraPago = fechaHoraPago;
	}
	public Double getMontoPago() {
		return montoPago;
	}
	public void setMontoPago(Double montoPago) {
		this.montoPago = montoPago;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
}
