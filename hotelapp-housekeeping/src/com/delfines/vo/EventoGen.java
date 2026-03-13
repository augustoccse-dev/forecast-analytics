package com.delfines.vo;

public class EventoGen {
	private Integer idEventoSede;
	private Integer idEvento;
	private Integer usuario;
	private Integer fechaHoraRegistro;
	
	private String fechaInicioEvento;
	private String fechaFinEvento;
	private String denominacion;
	private String descripcion;
	
	public Integer getIdEventoSede() {
		return idEventoSede;
	}
	public void setIdEventoSede(Integer idEventoSede) {
		this.idEventoSede = idEventoSede;
	}
	public Integer getIdEvento() {
		return idEvento;
	}
	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}
	public Integer getUsuario() {
		return usuario;
	}
	public void setUsuario(Integer usuario) {
		this.usuario = usuario;
	}
	public Integer getFechaHoraRegistro() {
		return fechaHoraRegistro;
	}
	public void setFechaHoraRegistro(Integer fechaHoraRegistro) {
		this.fechaHoraRegistro = fechaHoraRegistro;
	}
	public String getFechaInicioEvento() {
		return fechaInicioEvento;
	}
	public void setFechaInicioEvento(String fechaInicioEvento) {
		this.fechaInicioEvento = fechaInicioEvento;
	}
	public String getFechaFinEvento() {
		return fechaFinEvento;
	}
	public void setFechaFinEvento(String fechaFinEvento) {
		this.fechaFinEvento = fechaFinEvento;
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
	
	
}
