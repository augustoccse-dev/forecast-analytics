package com.delfines.vo;

public class Eventos {
	private Integer idEvento;
	private String fechaInicioEvento;
	private String fechaFinEvento;
	private String denominacion;
	private String descripcion;
	private Integer idArea;
	private Integer idUsuario;
	private String fechaHoraRegistro;
	private String area;
	private String ejecutivo;
	private Integer periodo;
	
	private EventoOrg eventoOrg;  
	private EventoSed eventoSed;
	private EventoEve eventoEve;
	private EventoAlo eventoAlo;
	private EventoAyB eventoAyB;
	private EventoMkt eventoMkt;
	
	public EventoOrg getEventoOrg() {
		return eventoOrg;
	}
	public void setEventoOrg(EventoOrg eventoOrg) {
		this.eventoOrg = eventoOrg;
	}
	public EventoSed getEventoSed() {
		return eventoSed;
	}
	public void setEventoSed(EventoSed eventoSed) {
		this.eventoSed = eventoSed;
	}
	public EventoEve getEventoEve() {
		return eventoEve;
	}
	public void setEventoEve(EventoEve eventoEve) {
		this.eventoEve = eventoEve;
	}
	public EventoAlo getEventoAlo() {
		return eventoAlo;
	}
	public void setEventoAlo(EventoAlo eventoAlo) {
		this.eventoAlo = eventoAlo;
	}
	public EventoAyB getEventoAyB() {
		return eventoAyB;
	}
	public void setEventoAyB(EventoAyB eventoAyB) {
		this.eventoAyB = eventoAyB;
	}
	public EventoMkt getEventoMkt() {
		return eventoMkt;
	}
	public void setEventoMkt(EventoMkt eventoMkt) {
		this.eventoMkt = eventoMkt;
	}
	public Integer getIdEvento() {
		return idEvento;
	}
	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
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
	public Integer getIdArea() {
		return idArea;
	}
	public void setIdArea(Integer idArea) {
		this.idArea = idArea;
	}
	public Integer getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getFechaHoraRegistro() {
		return fechaHoraRegistro;
	}
	public void setFechaHoraRegistro(String fechaHoraRegistro) {
		this.fechaHoraRegistro = fechaHoraRegistro;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public String getEjecutivo() {
		return ejecutivo;
	}
	public void setEjecutivo(String ejecutivo) {
		this.ejecutivo = ejecutivo;
	}
	public Integer getPeriodo() {
		return periodo;
	}
	public void setPeriodo(Integer periodo) {
		this.periodo = periodo;
	}
	
		
	
}
