package com.delfines.vo;

public class TipoCambio {
	private Integer idTipoCambio;
	private Double tipoCambioCompra;
	private Double tipoCambioVenta;
	private String fecha;
	private String fechaCambioYYMMDD;

	public Integer getIdTipoCambio() {
		return idTipoCambio;
	}
	public void setIdTipoCambio(Integer idTipoCambio) {
		this.idTipoCambio = idTipoCambio;
	}
	
	public Double getTipoCambioCompra() {
		return tipoCambioCompra;
	}
	public void setTipoCambioCompra(Double tipoCambioCompra) {
		this.tipoCambioCompra = tipoCambioCompra;
	}
	public Double getTipoCambioVenta() {
		return tipoCambioVenta;
	}
	public void setTipoCambioVenta(Double tipoCambioVenta) {
		this.tipoCambioVenta = tipoCambioVenta;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	
	public String getFechaCambioYYMMDD() {
		return fechaCambioYYMMDD;
	}
	public void setFechaCambioYYMMDD(String fechaCambioYYMMDD) {
		this.fechaCambioYYMMDD = fechaCambioYYMMDD;
	}
	
}
