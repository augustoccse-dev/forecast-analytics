package com.delfines.vo;

public class AsignaUsuario {
	private Integer idAsignaUsuario;
	private String fechaAsignacion;
	private Integer idUsuario;
	private String ejecutivo;
	private Integer idArea;
	private String actividad;
	private String area;
	
	public Integer getIdAsignaUsuario() {
		return idAsignaUsuario;
	}
	public void setIdAsignaUsuario(Integer idAsignaUsuario) {
		this.idAsignaUsuario = idAsignaUsuario;
	}
	public String getFechaAsignacion() {
		return fechaAsignacion;
	}
	public void setFechaAsignacion(String fechaAsignacion) {
		this.fechaAsignacion = fechaAsignacion;
	}
	public Integer getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getEjecutivo() {
		return ejecutivo;
	}
	public void setEjecutivo(String ejecutivo) {
		this.ejecutivo = ejecutivo;
	}
	public Integer getIdArea() {
		return idArea;
	}
	public void setIdArea(Integer idArea) {
		this.idArea = idArea;
	}
	public String getActividad() {
		return actividad;
	}
	public void setActividad(String actividad) {
		this.actividad = actividad;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
}