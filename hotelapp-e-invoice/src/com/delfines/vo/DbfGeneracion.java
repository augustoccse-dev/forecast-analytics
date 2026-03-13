package com.delfines.vo;

public class DbfGeneracion {
	private Integer idGeneraDbf;
	private String fechaGeneracion;
	private String fechaArchivo;
	private Integer cantidad;
	private String usuario;
	
	public Integer getIdGeneraDbf() {
		return idGeneraDbf;
	}
	public void setIdGeneraDbf(Integer idGeneraDbf) {
		this.idGeneraDbf = idGeneraDbf;
	}
	public String getFechaGeneracion() {
		return fechaGeneracion;
	}
	public void setFechaGeneracion(String fechaGeneracion) {
		this.fechaGeneracion = fechaGeneracion;
	}
	public String getFechaArchivo() {
		return fechaArchivo;
	}
	public void setFechaArchivo(String fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}
	public Integer getCantidad() {
		return cantidad;
	}
	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	
}
