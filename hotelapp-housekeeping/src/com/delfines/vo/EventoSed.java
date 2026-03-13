package com.delfines.vo;

public class EventoSed {
	private Integer idEventoSede;
	private Integer idEvento;
	private Integer idUsuario;
	private String usuario;
	
	private String fechaHoraRegistro;
	
	private String sedeActual;
	private String sedeAnterior;
	private Integer idPeriodicidad;
	private String periodicidad;
	private Integer vecesHotel;
	private Integer idContactoHotel;
	private String contactoHotel;

	public String getPeriodicidad() {
		return periodicidad;
	}
	public void setPeriodicidad(String periodicidad) {
		this.periodicidad = periodicidad;
	}
	public Integer getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getUsuario() {
		return usuario;
	}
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
	public String getFechaHoraRegistro() {
		return fechaHoraRegistro;
	}
	public void setFechaHoraRegistro(String fechaHoraRegistro) {
		this.fechaHoraRegistro = fechaHoraRegistro;
	}
	public String getSedeActual() {
		return sedeActual;
	}
	public void setSedeActual(String sedeActual) {
		this.sedeActual = sedeActual;
	}
	public String getSedeAnterior() {
		return sedeAnterior;
	}
	public void setSedeAnterior(String sedeAnterior) {
		this.sedeAnterior = sedeAnterior;
	}
	public Integer getIdPeriodicidad() {
		return idPeriodicidad;
	}
	public void setIdPeriodicidad(Integer idPeriodicidad) {
		this.idPeriodicidad = idPeriodicidad;
	}
	public Integer getVecesHotel() {
		return vecesHotel;
	}
	public void setVecesHotel(Integer vecesHotel) {
		this.vecesHotel = vecesHotel;
	}
	public Integer getIdContactoHotel() {
		return idContactoHotel;
	}
	public void setIdContactoHotel(Integer idContactoHotel) {
		this.idContactoHotel = idContactoHotel;
	}
	public String getContactoHotel() {
		return contactoHotel;
	}
	public void setContactoHotel(String contactoHotel) {
		this.contactoHotel = contactoHotel;
	}
	
	
	
}
