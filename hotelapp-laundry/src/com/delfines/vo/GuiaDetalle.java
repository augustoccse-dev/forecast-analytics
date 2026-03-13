package com.delfines.vo;

public class GuiaDetalle {
	private Integer idGuiaDetalle;
	private Integer idGuia;
	private Integer idServicio;
		private Double cantidad;
	private Double precioUnitario;
	private Double subtotal;
	private Double descuento;
	private Double recargo;
	private Double igv;
	private Double totalLinea;
	private String descripcion;
	private String denominacion;
	private Integer idDetalleLista;
	//
	private Double totalDescuento;
	private Double totalRecargo;
	private Double totalBruto;
	
	public Double getTotalBruto() {
		return totalBruto;
	}
	public void setTotalBruto(Double totalBruto) {
		this.totalBruto = totalBruto;
	}
	public Double getTotalDescuento() {
		return totalDescuento;
	}
	public void setTotalDescuento(Double totalDescuento) {
		this.totalDescuento = totalDescuento;
	}
	public Double getTotalRecargo() {
		return totalRecargo;
	}
	public void setTotalRecargo(Double totalRecargo) {
		this.totalRecargo = totalRecargo;
	}
	public Double getIgv() {
		return igv;
	}
	public void setIgv(Double igv) {
		this.igv = igv;
	}
	public String getDenominacion() {
		return denominacion;
	}
	public void setDenominacion(String denominacion) {
		this.denominacion = denominacion;
	}
	public Integer getIdGuiaDetalle() {
		return idGuiaDetalle;
	}
	public void setIdGuiaDetalle(Integer idGuiaDetalle) {
		this.idGuiaDetalle = idGuiaDetalle;
	}
	public Integer getIdGuia() {
		return idGuia;
	}
	public void setIdGuia(Integer idGuia) {
		this.idGuia = idGuia;
	}
	public Integer getIdServicio() {
		return idServicio;
	}
	public void setIdServicio(Integer idServicio) {
		this.idServicio = idServicio;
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
	public Double getSubtotal() {
		return subtotal;
	}
	public void setSubtotal(Double subtotal) {
		this.subtotal = subtotal;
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
	public Double getTotalLinea() {
		return totalLinea;
	}
	public void setTotalLinea(Double totalLinea) {
		this.totalLinea = totalLinea;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Integer getIdDetalleLista() {
		return idDetalleLista;
	}
	public void setIdDetalleLista(Integer idDetalleLista) {
		this.idDetalleLista = idDetalleLista;
	}
	
}
