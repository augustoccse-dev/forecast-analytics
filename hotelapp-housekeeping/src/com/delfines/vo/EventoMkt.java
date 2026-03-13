package com.delfines.vo;

public class EventoMkt {
	private Integer idEventoMkt;
	private Integer idEvento;
	private Integer idUsuario;
	private String usuario;
	private String fechaHoraRegistro;
	
	private String presenciaWeb;
	private String paginaWeb;
	
	private String nombreContacto;
	
	private String comentario;

	private String presenciaWebDesc;
	
	public String getPresenciaWebDesc() {
		presenciaWebDesc="--"; 
		if(presenciaWeb!=null){
			if(presenciaWeb.equals("S")){
				presenciaWebDesc="SI";
			}else if(presenciaWeb.equals("N")){
				presenciaWebDesc="NO";
			}else{
				presenciaWebDesc="--";
			}
		}
		return presenciaWebDesc;
	}
	
	public String getNombreContacto() {
		return nombreContacto;
	}

	public void setNombreContacto(String nombreContacto) {
		this.nombreContacto = nombreContacto;
	}
	
	public Integer getIdEventoMkt() {
		return idEventoMkt;
	}

	public void setIdEventoMkt(Integer idEventoMkt) {
		this.idEventoMkt = idEventoMkt;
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

	public String getPresenciaWeb() {
		return presenciaWeb;
	}

	public void setPresenciaWeb(String presenciaWeb) {
		this.presenciaWeb = presenciaWeb;
	}

	public String getPaginaWeb() {
		return paginaWeb;
	}

	public void setPaginaWeb(String paginaWeb) {
		this.paginaWeb = paginaWeb;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}
	
}
