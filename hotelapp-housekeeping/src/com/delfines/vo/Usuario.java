package com.delfines.vo;

public class Usuario {
	private Integer usuarioId;
	private String apellidosNombres;
	private Integer areaId;
	private String denominacionArea;
	private String username;
	private Integer perfilId;
	//--
	private Integer ticketDesde;
	private Integer ticketHasta;
	private Integer cantidad;
	private Integer metaEntrega;
	private Integer metaValidacion;
	//--
	private String perfil;
	//--
	private Integer idPerfilLead;
	private Integer idModulo;
	
	private Integer idPerfilEventos; 
	
	public Integer getIdPerfilEventos() {
		return idPerfilEventos;
	}

	public void setIdPerfilEventos(Integer idPerfilEventos) {
		this.idPerfilEventos = idPerfilEventos;
	}

	public Integer getIdModulo() {
		return idModulo;
	}

	public void setIdModulo(Integer idModulo) {
		this.idModulo = idModulo;
	}

	public Integer getIdPerfilLead() {
		return idPerfilLead;
	}

	public void setIdPerfilLead(Integer idPerfilLead) {
		this.idPerfilLead = idPerfilLead;
	}

	public String getPerfil() {
		String perfile="";
		if(perfilId==8){
			perfile="Sistemas";
		}
		if(perfilId==1){
			perfile="Supervisor";
		}
		if(perfilId==2){
			perfile="Operador";
		}
		if(perfilId==9){
			perfile="Administrador";
		}
		return perfile;
	}
	
	public Integer getTicketDesde() {
		return ticketDesde;
	}
	public void setTicketDesde(Integer ticketDesde) {
		this.ticketDesde = ticketDesde;
	}
	public Integer getTicketHasta() {
		return ticketHasta;
	}
	public void setTicketHasta(Integer ticketHasta) {
		this.ticketHasta = ticketHasta;
	}
	public Integer getCantidad() {
		return cantidad;
	}
	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
	public Integer getMetaEntrega() {
		return metaEntrega;
	}
	public void setMetaEntrega(Integer metaEntrega) {
		this.metaEntrega = metaEntrega;
	}
	public Integer getMetaValidacion() {
		return metaValidacion;
	}
	public void setMetaValidacion(Integer metaValidacion) {
		this.metaValidacion = metaValidacion;
	}
	public Integer getPerfilId() {
		return perfilId;
	}
	public void setPerfilId(Integer perfilId) {
		this.perfilId = perfilId;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public Integer getUsuarioId() {
		return usuarioId;
	}
	public void setUsuarioId(Integer usuarioId) {
		this.usuarioId = usuarioId;
	}
	public String getApellidosNombres() {
		return apellidosNombres;
	}
	public void setApellidosNombres(String apellidosNombres) {
		this.apellidosNombres = apellidosNombres;
	}
	public Integer getAreaId() {
		return areaId;
	}
	public void setAreaId(Integer areaId) {
		this.areaId = areaId;
	}
	public String getDenominacionArea() {
		return denominacionArea;
	}
	public void setDenominacionArea(String denominacionArea) {
		this.denominacionArea = denominacionArea;
	}
	
		
}
