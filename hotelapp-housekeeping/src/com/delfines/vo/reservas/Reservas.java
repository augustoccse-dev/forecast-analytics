package com.delfines.vo.reservas;

import com.delfines.business.Util;

public class Reservas {
	private Integer idReserva;
	private Integer idCliente;
	private Integer idEjecutivo;
	private Integer idTipoReserva;
	private Integer idOutlet;
	private Integer cantAdultos;
	private Integer cantMenores;
	private String fechaReserva;
	private String hhmmReserva;
	private Double ventaProyectada;
	private String comentarios;
	private String cliente;
	private String telefono;
	private String tipoReserva;
	private String mesa;
	private String vipclub;
	private String check;
	private String fechaCreacion;
	private String ejecutivo;
	private String outlet;
	
	private String selCliente;
	
	private Double checkVentaNeta;
	private String checkNroMicros;
	
	private String sCheckVentaNeta;
	
	public String getsCheckVentaNeta() {
		return Util.format(checkVentaNeta);
	}

	public void setsCheckVentaNeta(String sCheckVentaNeta) {
		this.sCheckVentaNeta = sCheckVentaNeta;
	}

	public Double getCheckVentaNeta() {
		return checkVentaNeta;
	}
	public void setCheckVentaNeta(Double checkVentaNeta) {
		this.checkVentaNeta = checkVentaNeta;
	}
	public String getCheckNroMicros() {
		return checkNroMicros;
	}
	public void setCheckNroMicros(String checkNroMicros) {
		this.checkNroMicros = checkNroMicros;
	}
	public String getSelCliente() {
		return selCliente.trim();
	}
	public void setSelCliente(String selCliente) {
		this.selCliente = selCliente;
	}
	public String getOutlet() {
		return outlet;
	}
	public void setOutlet(String outlet) {
		this.outlet = outlet;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getTipoReserva() {
		return tipoReserva;
	}
	public void setTipoReserva(String tipoReserva) {
		this.tipoReserva = tipoReserva;
	}
	public String getMesa() {
		return mesa;
	}
	public void setMesa(String mesa) {
		this.mesa = mesa;
	}
	public String getVipclub() {
		return vipclub;
	}
	public void setVipclub(String vipclub) {
		this.vipclub = vipclub;
	}
	public String getCheck() {
		return check;
	}
	public void setCheck(String check) {
		this.check = check;
	}
	public String getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(String fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public String getEjecutivo() {
		return ejecutivo;
	}
	public void setEjecutivo(String ejecutivo) {
		this.ejecutivo = ejecutivo;
	}
	public String getCliente() {
		return cliente.trim();
	}
	
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public Integer getIdReserva() {
		return idReserva;
	}
	public void setIdReserva(Integer idReserva) {
		this.idReserva = idReserva;
	}
	public Integer getIdCliente() {
		return idCliente;
	}
	public void setIdCliente(Integer idCliente) {
		this.idCliente = idCliente;
	}
	public Integer getIdEjecutivo() {
		return idEjecutivo;
	}
	public void setIdEjecutivo(Integer idEjecutivo) {
		this.idEjecutivo = idEjecutivo;
	}
	public Integer getIdTipoReserva() {
		return idTipoReserva;
	}
	public void setIdTipoReserva(Integer idTipoReserva) {
		this.idTipoReserva = idTipoReserva;
	}
	public Integer getIdOutlet() {
		return idOutlet;
	}
	public void setIdOutlet(Integer idOutlet) {
		this.idOutlet = idOutlet;
	}
	public Integer getCantAdultos() {
		return cantAdultos;
	}
	public void setCantAdultos(Integer cantAdultos) {
		this.cantAdultos = cantAdultos;
	}
	public Integer getCantMenores() {
		return cantMenores;
	}
	public void setCantMenores(Integer cantMenores) {
		this.cantMenores = cantMenores;
	}
	public String getFechaReserva() {
		return fechaReserva;
	}
	public void setFechaReserva(String fechaReserva) {
		this.fechaReserva = fechaReserva;
	}
	public String getHhmmReserva() {
		return hhmmReserva;
	}
	public void setHhmmReserva(String hhmmReserva) {
		this.hhmmReserva = hhmmReserva;
	}
	public Double getVentaProyectada() {
		return ventaProyectada;
	}
	public void setVentaProyectada(Double ventaProyectada) {
		this.ventaProyectada = ventaProyectada;
	}
	public String getComentarios() {
		return comentarios;
	}
	public void setComentarios(String comentarios) {
		this.comentarios = comentarios;
	}
}
