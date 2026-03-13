package com.delfines.vo;

import java.io.Serializable;

public class Servicio implements Serializable {
	private Integer idServicio;
	private String denominacion;
	private String descripcion;
	private String marca;
	//--
	private Double precioUnitario;
	private Integer idDetalleLista;
	
	//--
	private Integer idListaPrecio;
	
	public Integer getIdListaPrecio() {
		return idListaPrecio;
	}
	public void setIdListaPrecio(Integer idListaPrecio) {
		this.idListaPrecio = idListaPrecio;
	}
	public Integer getIdDetalleLista() {
		return idDetalleLista;
	}
	public void setIdDetalleLista(Integer idDetalleLista) {
		this.idDetalleLista = idDetalleLista;
	}
	public Double getPrecioUnitario() {
		return precioUnitario;
	}
	public void setPrecioUnitario(Double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}
	public Integer getIdServicio() {
		return idServicio;
	}
	public void setIdServicio(Integer idServicio) {
		this.idServicio = idServicio;
	}
	public String getDenominacion() {
		return denominacion;
	}
	public void setDenominacion(String denominacion) {
		this.denominacion = denominacion;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	
	
}
