package com.delfines.vo;

public class Guia {
	private Integer idGuia;
	private String numeroGuia;
	private Integer idCliente;
	private String fechaGuia;
	private String fechaComprometida;
	private String fechaEntrega;
	private Integer idListaPrecio;
	private Integer idPrioridad;
	private Integer idDescuento;
	private String comentario;
	private Double totalDescuento;
	private Double totalRecargo;
	private Double totalGeneral;
	private Double totalneto;
	//--
	private String denominacionCliente;
	private String denominacionPrioridad;
	private String denominacionListaPrecio;
	//--
	private Integer idComprobante;
	private Integer idPago;
	
	//--
	private String telefono;
	private String direccion;
	//--
	private String estado;
	
	//---
	private Integer estadoEntrega;
	private String comentarioEntrega;
	//--
	private String descripcionCliente;
	
	public String getDescripcionCliente() {
		return descripcionCliente;
	}
	public void setDescripcionCliente(String descripcionCliente) {
		this.descripcionCliente = descripcionCliente;
	}
	public Integer getEstadoEntrega() {
		return estadoEntrega;
	}
	public void setEstadoEntrega(Integer estadoEntrega) {
		this.estadoEntrega = estadoEntrega;
	}
	public String getComentarioEntrega() {
		return comentarioEntrega;
	}
	public void setComentarioEntrega(String comentarioEntrega) {
		this.comentarioEntrega = comentarioEntrega;
	}
	public Integer getIdDescuento() {
		return idDescuento;
	}
	public void setIdDescuento(Integer idDescuento) {
		this.idDescuento = idDescuento;
	}
	
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public Integer getIdComprobante() {
		return idComprobante;
	}
	public void setIdComprobante(Integer idComprobante) {
		this.idComprobante = idComprobante;
	}
	public Integer getIdPago() {
		return idPago;
	}
	public void setIdPago(Integer idPago) {
		this.idPago = idPago;
	}
	public String getDenominacionCliente() {
		return denominacionCliente;
	}
	public void setDenominacionCliente(String denominacionCliente) {
		this.denominacionCliente = denominacionCliente;
	}
	public String getDenominacionPrioridad() {
		return denominacionPrioridad;
	}
	public void setDenominacionPrioridad(String denominacionPrioridad) {
		this.denominacionPrioridad = denominacionPrioridad;
	}
	public String getDenominacionListaPrecio() {
		return denominacionListaPrecio;
	}
	public void setDenominacionListaPrecio(String denominacionListaPrecio) {
		this.denominacionListaPrecio = denominacionListaPrecio;
	}
	public Integer getIdGuia() {
		return idGuia;
	}
	public void setIdGuia(Integer idGuia) {
		this.idGuia = idGuia;
	}
	public String getNumeroGuia() {
		return numeroGuia;
	}
	public void setNumeroGuia(String numeroGuia) {
		this.numeroGuia = numeroGuia;
	}
	public Integer getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(Integer idCliente) {
		this.idCliente = idCliente;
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
	public Integer getIdListaPrecio() {
		return idListaPrecio;
	}
	public void setIdListaPrecio(Integer idListaPrecio) {
		this.idListaPrecio = idListaPrecio;
	}
	public Integer getIdPrioridad() {
		return idPrioridad;
	}
	public void setIdPrioridad(Integer idPrioridad) {
		this.idPrioridad = idPrioridad;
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
	public Double getTotalneto() {
		return totalneto;
	}
	public void setTotalneto(Double totalneto) {
		this.totalneto = totalneto;
	}
	
	
}

/*
BULK INSERT [Lead].[dbo].t_lead
FROM 'D:\claudio\13062018\myfile.csv'
WITH
(
    FIRSTROW = 2,
    FIELDTERMINATOR = ',',  --CSV field delimiter
    ROWTERMINATOR = '\n',   --Use to shift the control to next row
    TABLOCK
)
*/
