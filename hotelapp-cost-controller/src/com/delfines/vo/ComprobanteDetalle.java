package com.delfines.vo;

public class ComprobanteDetalle {
	private Integer idComprobanteDetalle;
	private Integer idComprobante;
	private Integer idServicio;
	private String denominacionServicio;
	
		private Double cantidad;
	private Double precioUnitario;
	private Double totalLinea;
	private Double descuento;
	private Double recargo;
	private Double igv;
	private Double subtotal;
	
	private Integer idGuiaDetalle;
	private Double subTotalNeto;
	
	public Double getSubTotalNeto() {
		return subTotalNeto;
	}
	public void setSubTotalNeto(Double subTotalNeto) {
		this.subTotalNeto = subTotalNeto;
	}
	public Integer getIdComprobanteDetalle() {
		return idComprobanteDetalle;
	}
	public void setIdComprobanteDetalle(Integer idComprobanteDetalle) {
		this.idComprobanteDetalle = idComprobanteDetalle;
	}
	public Integer getIdComprobante() {
		return idComprobante;
	}
	public void setIdComprobante(Integer idComprobante) {
		this.idComprobante = idComprobante;
	}
	public Integer getIdServicio() {
		return idServicio;
	}
	public void setIdServicio(Integer idServicio) {
		this.idServicio = idServicio;
	}
	public String getDenominacionServicio() {
		return denominacionServicio;
	}
	public void setDenominacionServicio(String denominacionServicio) {
		this.denominacionServicio = denominacionServicio;
	}
	public Double getCantidad() {
		return cantidad;
	}
	public void setCantidad(Double cantidad) {
		this.cantidad = cantidad;
	}
	public Double getPrecioUnitario() {
		return precioUnitario;
	}
	public void setPrecioUnitario(Double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}
	public Double getTotalLinea() {
		return totalLinea;
	}
	public void setTotalLinea(Double totalLinea) {
		this.totalLinea = totalLinea;
	}
	public Double getDescuento() {
		return descuento;
	}
	public void setDescuento(Double descuento) {
		this.descuento = descuento;
	}
	public Double getRecargo() {
		return recargo;
	}
	public void setRecargo(Double recargo) {
		this.recargo = recargo;
	}
	public Double getIgv() {
		return igv;
	}
	public void setIgv(Double igv) {
		this.igv = igv;
	}
	public Double getSubtotal() {
		return subtotal;
	}
	public void setSubtotal(Double subtotal) {
		this.subtotal = subtotal;
	}
	public Integer getIdGuiaDetalle() {
		return idGuiaDetalle;
	}
	public void setIdGuiaDetalle(Integer idGuiaDetalle) {
		this.idGuiaDetalle = idGuiaDetalle;
	}
	
}
