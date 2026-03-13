package com.delfines.vo;

public class ConsultaEstadoOrdenes {
	private Integer idGuia;
	private Integer idCliente;
	private String nroGuia;
	private String tipoCliente;
	private String tipoDocumento;
	private String nroDocumento;
	private String denominacionCliente;
	private String fechaGuia;
	private String fechaComprometida;
	private String fechaEntrega;
	private String listaPrecio;
	private String prioridad;
	private String comentario;
	private Double totalDescuento;
	private Double totalRecargo;
	private Double totalGeneral;
	private Double totalNeto;
	private String usuario;
	
	private Integer idGrupo;
	
	private String estadoEntrega;
	
	public String getEstadoEntrega() {
		return estadoEntrega;
	}
	public void setEstadoEntrega(String estadoEntrega) {
		this.estadoEntrega = estadoEntrega;
	}
	public Integer getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(Integer idCliente) {
		this.idCliente = idCliente;
	}
	
	public Integer getIdGrupo() {
		return idGrupo;
	}
	public void setIdGrupo(Integer idGrupo) {
		this.idGrupo = idGrupo;
	}
	public Integer getIdGuia() {
		return idGuia;
	}
	public void setIdGuia(Integer idGuia) {
		this.idGuia = idGuia;
	}
	public String getNroGuia() {
		return nroGuia;
	}
	public void setNroGuia(String nroGuia) {
		this.nroGuia = nroGuia;
	}
	public String getTipoCliente() {
		return tipoCliente;
	}
	public void setTipoCliente(String tipoCliente) {
		this.tipoCliente = tipoCliente;
	}
	public String getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}
	public String getNroDocumento() {
		return nroDocumento;
	}
	public void setNroDocumento(String nroDocumento) {
		this.nroDocumento = nroDocumento;
	}
	public String getDenominacionCliente() {
		return denominacionCliente;
	}
	public void setDenominacionCliente(String denominacionCliente) {
		this.denominacionCliente = denominacionCliente;
	}
	public String getFechaGuia() {
		return fechaGuia;
	}
	public void setFechaGuia(String fechaGuia) {
		this.fechaGuia = fechaGuia;
	}
	public String getFechaComprometida() {
		return fechaComprometida;
	}
	public void setFechaComprometida(String fechaComprometida) {
		this.fechaComprometida = fechaComprometida;
	}
	public String getFechaEntrega() {
		return fechaEntrega;
	}
	public void setFechaEntrega(String fechaEntrega) {
		this.fechaEntrega = fechaEntrega;
	}
	public String getListaPrecio() {
		return listaPrecio;
	}
	public void setListaPrecio(String listaPrecio) {
		this.listaPrecio = listaPrecio;
	}
	public String getPrioridad() {
		return prioridad;
	}
	public void setPrioridad(String prioridad) {
		this.prioridad = prioridad;
	}
	public String getComentario() {
		return comentario;
	}
	public void setComentario(String comentario) {
		this.comentario = comentario;
	}
	public Double getTotalDescuento() {
		return totalDescuento;
	}
	public void setTotalDescuento(Double totalDescuento) {
		this.totalDescuento = totalDescuento;
	}
	public Double getTotalRecargo() {
		return totalRecargo;
	}
	public void setTotalRecargo(Double totalRecargo) {
		this.totalRecargo = totalRecargo;
	}
	public Double getTotalGeneral() {
		return totalGeneral;
	}
	public void setTotalGeneral(Double totalGeneral) {
		this.totalGeneral = totalGeneral;
	}
	public Double getTotalNeto() {
		return totalNeto;
	}
	public void setTotalNeto(Double totalNeto) {
		this.totalNeto = totalNeto;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	
	
}
