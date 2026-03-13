package com.delfines.vo;

import com.delfines.business.Util;

public class EventoAlo {
	
	private Integer idEventoAlo;
	private Integer idEvento;
	private Integer idUsuario;
	private String usuario;
	private String fechaHoraRegistro;
	
	private String cotiza;
	private Integer idEjecutivo;
	private Integer idEjecutivo2;
	private Integer idEjecutivo3;
	private String ejecutivo;
	private String ejecutivo2;
	private String ejecutivo3;
	
	private Double revenue;
	private String comentario;
	
	private String cotizaDesc;
	private String frevenue;
	
	public String getFrevenue() {
		return Util.format(revenue);
	}
	
	public String getCotizaDesc() {
		cotizaDesc="--"; 
		if(cotiza!=null){
			if(cotiza.equals("S")){
				cotizaDesc="SI";
			}else if(cotiza.equals("N")){
				cotizaDesc="NO";
			}else{
				cotizaDesc="--";
			}
		}
		return cotizaDesc;
	}
	
	public Integer getIdEjecutivo3() {
		return idEjecutivo3;
	}

	public void setIdEjecutivo3(Integer idEjecutivo3) {
		this.idEjecutivo3 = idEjecutivo3;
	}

	public String getEjecutivo3() {
		return ejecutivo3;
	}

	public void setEjecutivo3(String ejecutivo3) {
		this.ejecutivo3 = ejecutivo3;
	}
	
	public Integer getIdEjecutivo2() {
		return idEjecutivo2;
	}

	public void setIdEjecutivo2(Integer idEjecutivo2) {
		this.idEjecutivo2 = idEjecutivo2;
	}

	public String getEjecutivo2() {
		return ejecutivo2;
	}

	public void setEjecutivo2(String ejecutivo2) {
		this.ejecutivo2 = ejecutivo2;
	}
	
	public Integer getIdEventoAlo() {
		return idEventoAlo;
	}
	public void setIdEventoAlo(Integer idEventoAlo) {
		this.idEventoAlo = idEventoAlo;
	}
	public Integer getIdEvento() {
		return idEvento;
	}
	public void setIdEvento(Integer idEvento) {
		this.idEvento = idEvento;
	}
	public Integer getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getFechaHoraRegistro() {
		return fechaHoraRegistro;
	}
	public void setFechaHoraRegistro(String fechaHoraRegistro) {
		this.fechaHoraRegistro = fechaHoraRegistro;
	}
	public String getCotiza() {
		return cotiza;
	}
	public void setCotiza(String cotiza) {
		this.cotiza = cotiza;
	}
	public Integer getIdEjecutivo() {
		return idEjecutivo;
	}
	public void setIdEjecutivo(Integer idEjecutivo) {
		this.idEjecutivo = idEjecutivo;
	}
	public String getEjecutivo() {
		return ejecutivo;
	}
	public void setEjecutivo(String ejecutivo) {
		this.ejecutivo = ejecutivo;
	}
	public Double getRevenue() {
		return revenue;
	}
	public void setRevenue(Double revenue) {
		this.revenue = revenue;
	}
	
	public String getComentario() {
		return comentario;
	}
	public void setComentario(String comentario) {
		this.comentario = comentario;
	}
	
}
