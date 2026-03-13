package com.delfines.vo;

public class Usuario {
	private Integer usuarioId;
	private String apellidosNombres;
	private Integer areaId;
	private String denominacionArea;
	private String username;
	private Integer perfilId;
	private String perfil;
	private Integer idPerfilLead;

	private Integer idEmpresa;
	
	public Integer getIdEmpresa() {
		return idEmpresa;
	}

	public void setIdEmpresa(Integer idEmpresa) {
		this.idEmpresa = idEmpresa;
	}

	public Integer getIdPerfilLead() {
		return idPerfilLead;
	}


	public void setIdPerfilLead(Integer idPerfilLead) {
		this.idPerfilLead = idPerfilLead;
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
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public Integer getPerfilId() {
		return perfilId;
	}
	public void setPerfilId(Integer perfilId) {
		this.perfilId = perfilId;
	}
	public String getPerfil() {
		return perfil;
	}
	public void setPerfil(String perfil) {
		this.perfil = perfil;
	}
}
